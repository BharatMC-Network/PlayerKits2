package pk.ajneb97.managers;

import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.UUID;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class DependencyManagerTest {

    private Server previousServer;

    @AfterEach
    void restoreBukkitServer() throws Exception {
        Field serverField = Bukkit.class.getDeclaredField("server");
        serverField.setAccessible(true);
        serverField.set(null, previousServer);
    }

    @Test
    void combatAndJailHelpersAreFailureSafeWithoutBukkitServer() {
        assertDoesNotThrow(() -> {
            Method inCombat = DependencyManager.class.getDeclaredMethod("isPlayerInCombat", Player.class);
            Method isJailed = DependencyManager.class.getDeclaredMethod("isPlayerJailed", Player.class);
            assertEquals(boolean.class, inCombat.getReturnType());
            assertEquals(boolean.class, isJailed.getReturnType());
        });
    }

    @Test
    void returnsTrueWhenFakeBharatCoreReportsInCombatAndJailed() throws Exception {
        UUID playerId = UUID.randomUUID();
        installFakeServer(createFakeBharatCore(true, true, true));

        DependencyManager manager = new DependencyManager(null);
        Player player = createFakePlayer(playerId);

        assertTrue(manager.isPlayerInCombat(player));
        assertTrue(manager.isPlayerJailed(player));
    }

    @Test
    void returnsFalseWhenFakeBharatCoreReportsNotInCombatAndNotJailed() throws Exception {
        UUID playerId = UUID.randomUUID();
        installFakeServer(createFakeBharatCore(true, false, false));

        DependencyManager manager = new DependencyManager(null);
        Player player = createFakePlayer(playerId);

        assertFalse(manager.isPlayerInCombat(player));
        assertFalse(manager.isPlayerJailed(player));
    }

    @Test
    void returnsFalseWhenBharatCoreIsDisabledOrMissingOrPlayerIsNull() throws Exception {
        UUID playerId = UUID.randomUUID();
        Player player = createFakePlayer(playerId);

        installFakeServer(createFakeBharatCore(false, true, true));
        DependencyManager disabledManager = new DependencyManager(null);
        assertFalse(disabledManager.isPlayerInCombat(player));
        assertFalse(disabledManager.isPlayerJailed(player));

        installFakeServer(null);
        DependencyManager missingManager = new DependencyManager(null);
        assertFalse(missingManager.isPlayerInCombat(player));
        assertFalse(missingManager.isPlayerJailed(player));
        assertFalse(missingManager.isPlayerInCombat(null));
        assertFalse(missingManager.isPlayerJailed(null));
    }

    private void installFakeServer(final Plugin bharatCore) throws Exception {
        Field serverField = Bukkit.class.getDeclaredField("server");
        serverField.setAccessible(true);
        previousServer = (Server) serverField.get(null);

        final PluginManager pluginManager = (PluginManager) Proxy.newProxyInstance(
                DependencyManagerTest.class.getClassLoader(),
                new Class<?>[]{PluginManager.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) {
                        if ("getPlugin".equals(method.getName()) && args != null && args.length == 1) {
                            if ("Bharatcore".equals(args[0])) {
                                return bharatCore;
                            }
                            return null;
                        }
                        return defaultValue(method.getReturnType());
                    }
                }
        );

        final Logger logger = Logger.getLogger("DependencyManagerTest");
        Server server = (Server) Proxy.newProxyInstance(
                DependencyManagerTest.class.getClassLoader(),
                new Class<?>[]{Server.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) {
                        String name = method.getName();
                        if ("getPluginManager".equals(name)) {
                            return pluginManager;
                        }
                        if ("getLogger".equals(name)) {
                            return logger;
                        }
                        return defaultValue(method.getReturnType());
                    }
                }
        );
        serverField.set(null, server);
    }

    private static Plugin createFakeBharatCore(final boolean enabled, final boolean inCombat, final boolean jailed) {
        final FakeCombatManager combatManager = new FakeCombatManager(inCombat);
        final FakeJailManager jailManager = new FakeJailManager(jailed);
        return (Plugin) Proxy.newProxyInstance(
                DependencyManagerTest.class.getClassLoader(),
                new Class<?>[]{Plugin.class, FakeBharatCoreApi.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) {
                        String name = method.getName();
                        if ("isEnabled".equals(name)) {
                            return enabled;
                        }
                        if ("getName".equals(name)) {
                            return "Bharatcore";
                        }
                        if ("getCombatManager".equals(name)) {
                            return combatManager;
                        }
                        if ("getJailManager".equals(name)) {
                            return jailManager;
                        }
                        return defaultValue(method.getReturnType());
                    }
                }
        );
    }

    private static Player createFakePlayer(final UUID uuid) {
        return (Player) Proxy.newProxyInstance(
                DependencyManagerTest.class.getClassLoader(),
                new Class<?>[]{Player.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) {
                        if ("getUniqueId".equals(method.getName())) {
                            return uuid;
                        }
                        return defaultValue(method.getReturnType());
                    }
                }
        );
    }

    private static Object defaultValue(Class<?> returnType) {
        if (!returnType.isPrimitive()) {
            return null;
        }
        if (returnType == boolean.class) {
            return false;
        }
        if (returnType == byte.class) {
            return (byte) 0;
        }
        if (returnType == short.class) {
            return (short) 0;
        }
        if (returnType == int.class) {
            return 0;
        }
        if (returnType == long.class) {
            return 0L;
        }
        if (returnType == float.class) {
            return 0.0f;
        }
        if (returnType == double.class) {
            return 0.0d;
        }
        if (returnType == char.class) {
            return '\0';
        }
        return null;
    }

    public interface FakeBharatCoreApi {
        FakeCombatManager getCombatManager();
        FakeJailManager getJailManager();
    }

    public static class FakeCombatManager {
        private final boolean inCombat;
        FakeCombatManager(boolean inCombat) { this.inCombat = inCombat; }
        public boolean isInCombat(UUID uuid) { return inCombat; }
    }

    public static class FakeJailManager {
        private final boolean jailed;
        FakeJailManager(boolean jailed) { this.jailed = jailed; }
        public boolean isJailed(UUID uuid) { return jailed; }
    }
}
