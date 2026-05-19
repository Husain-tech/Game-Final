package dk.sdu.cbse.common.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameKeysTest {

    private GameKeys keys;

    @BeforeEach
    void setUp() {
        keys = new GameKeys();
    }

    @Test
    void freshKeysAreUp() {
        assertFalse(keys.isDown(GameKeys.UP));
        assertFalse(keys.isDown(GameKeys.LEFT));
        assertFalse(keys.isDown(GameKeys.RIGHT));
        assertFalse(keys.isDown(GameKeys.SPACE));
    }

    @Test
    void setKeyChangesIsDownState() {
        keys.setKey(GameKeys.LEFT, true);
        assertTrue(keys.isDown(GameKeys.LEFT));

        keys.setKey(GameKeys.LEFT, false);
        assertFalse(keys.isDown(GameKeys.LEFT));
    }

    @Test
    void isPressedTriggersOnEdge() {
        keys.setKey(GameKeys.SPACE, true);
        assertTrue(keys.isPressed(GameKeys.SPACE),
                "First time the key is down, isPressed should fire");

        keys.update();
        assertFalse(keys.isPressed(GameKeys.SPACE),
                "After update(), held-but-not-changed key is no longer 'just pressed'");
    }

    @Test
    void isPressedDoesNotTriggerWhenKeyStaysDown() {
        keys.setKey(GameKeys.UP, true);
        keys.update();

        keys.setKey(GameKeys.UP, true);
        assertFalse(keys.isPressed(GameKeys.UP));
        assertTrue(keys.isDown(GameKeys.UP));
    }
}
