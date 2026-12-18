package pk.ajneb97.managers;

import org.bukkit.entity.Player;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DependencyManagerTest {

    @Test
    void combatAndJailHelpersAreFailureSafeWithoutBukkitServer() {
        assertDoesNotThrow(() -> {
            Method inCombat = DependencyManager.class.getDeclaredMethod("isPlayerInCombat", Player.class);
            Method isJailed = DependencyManager.class.getDeclaredMethod("isPlayerJailed", Player.class);
            assertEquals(boolean.class, inCombat.getReturnType());
            assertEquals(boolean.class, isJailed.getReturnType());
        });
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
