package dk.sdu.cbse.player;

import dk.sdu.cbse.common.bullet.BulletSPI;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;

import java.util.Optional;
import java.util.ServiceLoader;

public class PlayerControlSystem implements IEntityProcessingService {

    private static final double TURN_DEG = 5;
    private static final double THRUST   = 1;

    private boolean spaceReleased = true;

    @Override
    public void process(GameData gameData, World world) {
        GameKeys keys = gameData.getKeys();

        for (Entity raw : world.getEntities(Player.class)) {
            handleSteering(raw, keys);
            handleThrust  (raw, keys);
            handleShooting(raw, keys, world, gameData);
            clampToScreen (raw, gameData);
        }
    }


    private void handleSteering(Entity ship, GameKeys keys) {
        if (keys.isDown(GameKeys.LEFT))  ship.setRotation(ship.getRotation() - TURN_DEG);
        if (keys.isDown(GameKeys.RIGHT)) ship.setRotation(ship.getRotation() + TURN_DEG);
    }

    private void handleThrust(Entity ship, GameKeys keys) {
        if (!keys.isDown(GameKeys.UP)) return;
        double rad = Math.toRadians(ship.getRotation());
        ship.setX(ship.getX() + Math.cos(rad) * THRUST);
        ship.setY(ship.getY() + Math.sin(rad) * THRUST);
    }

    private void handleShooting(Entity ship, GameKeys keys, World world, GameData gameData) {
        if (keys.isDown(GameKeys.SPACE)) {
            if (spaceReleased) {
                bulletProvider().ifPresent(spi ->
                        world.addEntity(spi.createBullet(ship, gameData))
                );
                spaceReleased = false;
            }
        } else {
            spaceReleased = true;
        }
    }

    private void clampToScreen(Entity ship, GameData gameData) {
        double maxX = gameData.getDisplayWidth();
        double maxY = gameData.getDisplayHeight();

        if (ship.getX() < 0)    ship.setX(1);
        if (ship.getX() > maxX) ship.setX(maxX - 1);
        if (ship.getY() < 0)    ship.setY(1);
        if (ship.getY() > maxY) ship.setY(maxY - 1);
    }

    private Optional<BulletSPI> bulletProvider() {
        return ServiceLoader.load(BulletSPI.class).findFirst();
    }
}
