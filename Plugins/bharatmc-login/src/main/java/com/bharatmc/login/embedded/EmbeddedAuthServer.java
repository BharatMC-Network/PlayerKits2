package com.bharatmc.login.embedded;

import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.ServerInfo;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-process Netty Minecraft backend listener running inside the bharatmc-login plugin.
 * Binds strictly to 127.0.0.1 on an ephemeral port and registers with Velocity's ServerInfo registry.
 */
public class EmbeddedAuthServer {
    private static final Logger LOGGER = LoggerFactory.getLogger(EmbeddedAuthServer.class);
    public static final String SERVER_NAME = "auth-limbo";

    private final ProxyServer proxyServer;
    private EventLoopGroup bossGroup;
    private EventLoopGroup workerGroup;
    private Channel serverChannel;
    private ServerInfo serverInfo;
    private int boundPort = -1;

    private final Map<UUID, EmbeddedAuthSession> sessionsByUuid = new ConcurrentHashMap<>();
    private final Map<String, EmbeddedAuthSession> sessionsByName = new ConcurrentHashMap<>();
    private volatile EmbeddedAuthCoordinator coordinator;

    public EmbeddedAuthServer(ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
    }

    public ProxyServer getProxyServer() {
        return proxyServer;
    }

    public void setCoordinator(EmbeddedAuthCoordinator coordinator) {
        this.coordinator = coordinator;
    }

    public EmbeddedAuthCoordinator getCoordinator() {
        return coordinator;
    }

    /**
     * Starts the Netty server on 127.0.0.1 and registers it with Velocity.
     */
    public synchronized int start() throws Exception {
        if (serverChannel != null && serverChannel.isActive()) {
            return boundPort;
        }

        this.bossGroup = new NioEventLoopGroup(1);
        this.workerGroup = new NioEventLoopGroup(2);

        ServerBootstrap bootstrap = new ServerBootstrap();
        bootstrap.group(bossGroup, workerGroup)
                 .channel(NioServerSocketChannel.class)
                 .childHandler(new EmbeddedAuthChannelInitializer(this))
                 .childOption(ChannelOption.TCP_NODELAY, true)
                 .childOption(ChannelOption.SO_KEEPALIVE, true);

        // Bind strictly to loopback (ephemeral port 0)
        this.serverChannel = bootstrap.bind("127.0.0.1", 0).sync().channel();
        this.boundPort = ((InetSocketAddress) serverChannel.localAddress()).getPort();

        // Register ServerInfo in Velocity via public API
        this.serverInfo = new ServerInfo(SERVER_NAME, new InetSocketAddress("127.0.0.1", boundPort));
        proxyServer.registerServer(serverInfo);

        LOGGER.info("[EmbeddedAuthServer] In-process auth limbo listening on 127.0.0.1:{} and registered as '{}'", boundPort, SERVER_NAME);
        return boundPort;
    }

    /**
     * Gracefully stops the Netty server and unregisters it from Velocity.
     */
    public synchronized void stop() {
        LOGGER.info("[EmbeddedAuthServer] Stopping in-process auth limbo...");

        // Unregister from Velocity if registered
        if (proxyServer != null && serverInfo != null) {
            try {
                proxyServer.unregisterServer(serverInfo);
                LOGGER.info("[EmbeddedAuthServer] Unregistered '{}' from Velocity", SERVER_NAME);
            } catch (Exception e) {
                LOGGER.warn("[EmbeddedAuthServer] Error unregistering server from Velocity: {}", e.getMessage());
            }
            this.serverInfo = null;
        }

        // Close server channel
        if (serverChannel != null) {
            try {
                serverChannel.close().syncUninterruptibly();
            } catch (Exception ignored) {}
            this.serverChannel = null;
        }

        // Shutdown Netty groups
        if (bossGroup != null) {
            bossGroup.shutdownGracefully();
            this.bossGroup = null;
        }
        if (workerGroup != null) {
            workerGroup.shutdownGracefully();
            this.workerGroup = null;
        }

        sessionsByUuid.clear();
        sessionsByName.clear();
        LOGGER.info("[EmbeddedAuthServer] In-process auth limbo stopped.");
    }

    public boolean isActive() {
        return serverChannel != null && serverChannel.isActive();
    }

    public int getBoundPort() {
        return boundPort;
    }

    public ServerInfo getServerInfo() {
        return serverInfo;
    }

    public void registerSession(EmbeddedAuthSession session) {
        if (session.getUuid() != null) {
            sessionsByUuid.put(session.getUuid(), session);
        }
        if (session.getUsername() != null) {
            sessionsByName.put(session.getUsername().toLowerCase(), session);
        }
        if (coordinator != null) {
            coordinator.attachSession(session);
        }
    }

    public void unregisterSession(EmbeddedAuthSession session) {
        if (session.getUuid() != null) {
            sessionsByUuid.remove(session.getUuid(), session);
        }
        if (session.getUsername() != null) {
            sessionsByName.remove(session.getUsername().toLowerCase(), session);
        }
        if (coordinator != null) {
            coordinator.detachSession(session);
        }
    }

    public EmbeddedAuthSession getSession(UUID uuid) {
        return uuid != null ? sessionsByUuid.get(uuid) : null;
    }

    public EmbeddedAuthSession getSession(String username) {
        return username != null ? sessionsByName.get(username.toLowerCase()) : null;
    }
}
