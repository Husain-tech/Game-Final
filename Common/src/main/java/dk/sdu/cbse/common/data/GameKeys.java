package dk.sdu.cbse.common.data;

public class GameKeys {

    public static final int UP    = 0;
    public static final int LEFT  = 1;
    public static final int RIGHT = 2;
    public static final int SPACE = 3;
    public static final int DOWN  = 20;

    private static final int NUM_KEYS = 4;

    private static boolean[] keys;
    private static boolean[] previousKeys;

    public GameKeys() {
        keys         = new boolean[NUM_KEYS];
        previousKeys = new boolean[NUM_KEYS];
    }

    public void update() {
        System.arraycopy(keys, 0, previousKeys, 0, NUM_KEYS);
    }

    public void setKey(int keyId, boolean pressed) {
        keys[keyId] = pressed;
    }

    public boolean isDown(int keyId) {
        return keys[keyId];
    }

    public boolean isPressed(int keyId) {
        return keys[keyId] && !previousKeys[keyId];
    }
}
