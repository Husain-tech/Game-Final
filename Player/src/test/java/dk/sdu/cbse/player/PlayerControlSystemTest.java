package dk.sdu.cbse.player;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerControlSystemTest {

    private World    world;
    private GameData gameData;
    private Player   ship;
    private PlayerControlSystem system;

    @BeforeEach
    void setUp() {
        world    = new World();
        gameData = new GameData();
        gameData.setDisplayWidth(800);
        gameData.setDisplayHeight(600);

        ship = new Player();
        ship.setX(400);
        ship.setY(300);
        ship.setRotation(0);
        ship.setRadius(8);
        world.addEntity(ship);

        system = new PlayerControlSystem();
    }

    @Test
    void leftKeyRotatesCounterClockwise() {
        gameData.getKeys().setKey(GameKeys.LEFT, true);
        double before = ship.getRotation();

        system.process(gameData, world);

        assertTrue(ship.getRotation() < before,
                "LEFT should decrease rotation");
    }

    @Test
    void rightKeyRotatesClockwise() {
        gameData.getKeys().setKey(GameKeys.RIGHT, true);
        double before = ship.getRotation();

        system.process(gameData, world);

        assertTrue(ship.getRotation() > before,
                "RIGHT should increase rotation");
    }

    @Test
    void upKeyMovesShipInFacingDirection() {
        ship.setRotation(0);
        gameData.getKeys().setKey(GameKeys.UP, true);
        double startX = ship.getX();
        double startY = ship.getY();

        system.process(gameData, world);

        assertTrue(ship.getX() > startX, "Facing 0° should move +X");
        assertEquals(startY, ship.getY(), 0.0001,
                "Facing 0° should not change Y");
    }

    @Test
    void noKeyHeldLeavesShipAlone() {
        double x0 = ship.getX();
        double y0 = ship.getY();
        double r0 = ship.getRotation();

        system.process(gameData, world);

        assertEquals(x0, ship.getX(), 0.0001);
        assertEquals(y0, ship.getY(), 0.0001);
        assertEquals(r0, ship.getRotation(), 0.0001);
    }

    @Test
    void shipIsClampedInsideTheScreen() {
        ship.setX(-50);
        ship.setY(-50);

        system.process(gameData, world);

        assertTrue(ship.getX() >= 0);
        assertTrue(ship.getY() >= 0);
    }
}
