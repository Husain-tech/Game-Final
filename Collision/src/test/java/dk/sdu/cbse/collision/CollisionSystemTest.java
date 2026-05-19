package dk.sdu.cbse.collision;

import dk.sdu.cbse.common.bullet.Bullet;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CollisionSystemTest {

    private World world;
    private GameData gameData;
    private CollisionSystem system;

    @BeforeEach
    void setUp() {
        world    = new World();
        gameData = new GameData();
        system   = new CollisionSystem();
    }


    @Test
    void bulletAndEnemyAtSameSpotBothDisappear() {
        Bullet shot = bullet(100, 100);
        Entity foe  = entity("Enemy", 100, 100, 8);

        String bulletId = world.addEntity(shot);
        String enemyId  = world.addEntity(foe);

        system.process(gameData, world);

        assertNull(world.getEntity(bulletId), "Bullet should be removed");
        assertNull(world.getEntity(enemyId),  "Enemy should be removed");
    }

    @Test
    void distantEntitiesDoNotCollide() {
        Bullet shot = bullet(0, 0);
        Entity foe  = entity("Enemy", 500, 500, 8);

        String bulletId = world.addEntity(shot);
        String enemyId  = world.addEntity(foe);

        system.process(gameData, world);

        assertNotNull(world.getEntity(bulletId));
        assertNotNull(world.getEntity(enemyId));
    }

    @Test
    void playerAndEnemyCollisionRemovesBoth() {
        Entity ship = entity("Player", 50, 50, 8);
        Entity foe  = entity("Enemy",  52, 50, 8);

        String playerId = world.addEntity(ship);
        String enemyId  = world.addEntity(foe);

        system.process(gameData, world);

        assertNull(world.getEntity(playerId));
        assertNull(world.getEntity(enemyId));
    }

    @Test
    void bulletPassingByPlayerIsStillConsumed() {
        Bullet shot = bullet(10, 10);
        Entity ship = entity("Player", 11, 10, 8);

        String bulletId = world.addEntity(shot);
        String playerId = world.addEntity(ship);

        system.process(gameData, world);

        assertNull(world.getEntity(bulletId), "Bullet hitting player is destroyed");
        assertNotNull(world.getEntity(playerId), "Player survives bullet hit in this game design");
    }


    private Bullet bullet(double x, double y) {
        Bullet b = new Bullet();
        b.setX(x); b.setY(y); b.setRadius(2);
        return b;
    }

    private Entity entity(String typeName, double x, double y, float radius) {
        Entity e = new Entity();
        e.setType(typeName);
        e.setX(x); e.setY(y); e.setRadius(radius);
        return e;
    }
}
