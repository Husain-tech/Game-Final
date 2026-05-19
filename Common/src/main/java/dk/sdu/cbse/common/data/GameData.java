package dk.sdu.cbse.common.data;

public class GameData {

    private int displayWidth  = 800;
    private int displayHeight = 800;

    private final GameKeys keys = new GameKeys();

    private float deltaTime;


    public int getDisplayWidth()                  { return displayWidth; }
    public void setDisplayWidth(int width)        { this.displayWidth = width; }

    public int getDisplayHeight()                 { return displayHeight; }
    public void setDisplayHeight(int height)      { this.displayHeight = height; }


    public GameKeys getKeys() {
        return keys;
    }


    public float  getDeltaTime()                  { return deltaTime; }
    public void   setDeltaTime(float deltaTime)   { this.deltaTime = deltaTime; }

    public double getDelta()                      { return deltaTime; }
}
