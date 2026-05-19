package dk.sdu.cbse.asteroids;

import dk.sdu.CommonAsteroids.Asteroids;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IGamePluginService;

import java.util.Random;

public class AsteroidsPlugin implements IGamePluginService {

    private static final int    WAVE_SIZE       = 15;
    private static final double SPEED_LOWER     = 20;
    private static final double SPEED_UPPER     = 60;
    private static final int    BASE_SIZE       = 6;
    private static final int    SIZE_VARIANCE   = 7;

    private final Random rng = new Random();

    @Override
    public void start(GameData gameData, World world) {
        int width  = gameData.getDisplayWidth();
        int height = gameData.getDisplayHeight();

        for (int i = 0; i < WAVE_SIZE; i++) {
            world.addEntity(spawnRock(width, height));
        }
    }

    @Override
    public void stop(GameData gameData, World world) {
        world.getEntities(Asteroids.class).forEach(world::removeEntity);
    }


    private Asteroids spawnRock(int width, int height) {
        Asteroids rock = new Asteroids();

        float radius = BASE_SIZE + rng.nextInt(SIZE_VARIANCE);
        rock.setRadius(radius);
        rock.setPolygonCoordinates(
                 radius, -radius,
                -radius, -radius,
                -radius,  radius,
                 radius,  radius
        );

        rock.setX(rng.nextDouble() * width);
        rock.setY(rng.nextDouble() * height);

        double headingDeg = rng.nextDouble() * 360.0;
        rock.setRotation(headingDeg);

        double speed       = SPEED_LOWER + rng.nextDouble() * (SPEED_UPPER - SPEED_LOWER);
        double headingRad  = Math.toRadians(headingDeg);
        rock.setDx(Math.cos(headingRad) * speed);
        rock.setDy(Math.sin(headingRad) * speed);

        return rock;
    }
}
