/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.bootstrap;

import com.jakub.jpremium.library.org.apache.http.ExceptionLogger;
import com.jakub.jpremium.library.org.apache.http.HttpConnectionFactory;
import com.jakub.jpremium.library.org.apache.http.HttpServerConnection;
import com.jakub.jpremium.library.org.apache.http.config.SocketConfig;
import com.jakub.jpremium.library.org.apache.http.impl.bootstrap.Worker;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpService;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

class RequestListener
implements Runnable {
    private final SocketConfig socketConfig;
    private final ServerSocket serversocket;
    private final HttpService httpService;
    private final HttpConnectionFactory<? extends HttpServerConnection> connectionFactory;
    private final ExceptionLogger exceptionLogger;
    private final ExecutorService executorService;
    private final AtomicBoolean terminated;

    public RequestListener(SocketConfig socketConfig, ServerSocket serverSocket, HttpService httpService, HttpConnectionFactory<? extends HttpServerConnection> httpConnectionFactory, ExceptionLogger exceptionLogger, ExecutorService executorService) {
        this.socketConfig = socketConfig;
        this.serversocket = serverSocket;
        this.connectionFactory = httpConnectionFactory;
        this.httpService = httpService;
        this.exceptionLogger = exceptionLogger;
        this.executorService = executorService;
        this.terminated = new AtomicBoolean(false);
    }

    @Override
    public void run() {
        try {
            while (!this.isTerminated() && !Thread.interrupted()) {
                Socket socket = this.serversocket.accept();
                socket.setSoTimeout(this.socketConfig.getSoTimeout());
                socket.setKeepAlive(this.socketConfig.isSoKeepAlive());
                socket.setTcpNoDelay(this.socketConfig.isTcpNoDelay());
                if (this.socketConfig.getRcvBufSize() > 0) {
                    socket.setReceiveBufferSize(this.socketConfig.getRcvBufSize());
                }
                if (this.socketConfig.getSndBufSize() > 0) {
                    socket.setSendBufferSize(this.socketConfig.getSndBufSize());
                }
                if (this.socketConfig.getSoLinger() >= 0) {
                    socket.setSoLinger(true, this.socketConfig.getSoLinger());
                }
                HttpServerConnection httpServerConnection = this.connectionFactory.createConnection(socket);
                Worker worker = new Worker(this.httpService, httpServerConnection, this.exceptionLogger);
                this.executorService.execute(worker);
            }
        }
        catch (Exception exception) {
            this.exceptionLogger.log(exception);
        }
    }

    public boolean isTerminated() {
        return this.terminated.get();
    }

    public void terminate() {
        if (this.terminated.compareAndSet(false, true)) {
            this.serversocket.close();
        }
    }
}

