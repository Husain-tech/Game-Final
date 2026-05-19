package dk.sdu.cbse.enemy;

import dk.sdu.cbse.common.bullet.BulletSPI;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;

import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;

public class EnemyControlSystem implements IEntityProcessingService {

    private static final double FIRE_INTERVAL = 10.0;

    private final Map<String, Double> nextShotIn = new HashMap<>();

    private final BulletSPI weapon = ServiceLoader.load(BulletSPI.class)
            .findFirst()
            .orElse(null);


    @Override
    public void process(GameData gameData, World world) {
        final float  dt     = gameData.getDeltaTime();
        final int    width  = gameData.getDisplayWidth();
        final int    height = gameData.getDisplayHeight();

        for (Entity raw : world.getEntities(Enemy.class)) {
            Enemy ship = (Enemy) raw;

            spin   (ship, dt);
            advance(ship, dt, width, height);
            tryFire(ship, dt, world, gameData);
        }
    }


    private void spin(Enemy ship, float dt) {
        ship.setRotation(ship.getRotation() + Enemy.ROT_SPEED * dt);
    }

    private void advance(Enemy ship, float dt, int width, int height) {
        double nx = ship.getX() + ship.getDx() * dt;
        double ny = ship.getY() + ship.getDy() * dt;

        if (nx < 0)        nx = width;
        else if (nx > width)  nx = 0;
        if (ny < 0)        ny = height;
        else if (ny > height) ny = 0;

        ship.setX(nx);
        ship.setY(ny);
    }


    private void tryFire(Enemy ship, float dt, World world, GameData gameData) {
        if (weapon == null) return;

        String id = ship.getID();
        double remaining = nextShotIn.getOrDefault(id, FIRE_INTERVAL) - dt;

        if (remaining <= 0.0) {
            world.addEntity(weapon.createBullet(ship, gameData));
            remaining = FIRE_INTERVAL;
        }
        nextShotIn.put(id, remaining);
    }
}
