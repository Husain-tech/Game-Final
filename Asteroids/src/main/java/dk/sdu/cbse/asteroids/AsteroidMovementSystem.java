package dk.sdu.cbse.asteroids;

import dk.sdu.CommonAsteroids.Asteroids;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;

public class AsteroidMovementSystem implements IEntityProcessingService {

    private static final double DIFFICULTY_RAMP = 0.05;

    private double accumulatedSeconds = 0.0;


    @Override
    public void process(GameData gameData, World world) {
        double dt = gameData.getDelta();
        accumulatedSeconds += dt;

        double multiplier = 1.0 + DIFFICULTY_RAMP * accumulatedSeconds;

        double width  = gameData.getDisplayWidth();
        double height = gameData.getDisplayHeight();

        for (Entity rock : world.getEntities(Asteroids.class)) {
            move(rock, dt, multiplier);
            wrap(rock, width, height);
        }
    }

    private void move(Entity rock, double dt, double multiplier) {
        rock.setX(rock.getX() + rock.getDx() * dt * multiplier);
        rock.setY(rock.getY() + rock.getDy() * dt * multiplier);
    }

    private void wrap(Entity rock, double width, double height) {
        double r = rock.getRadius();

        if (rock.getX() < -r)         rock.setX(width + r);
        else if (rock.getX() > width + r) rock.setX(-r);

        if (rock.getY() < -r)         rock.setY(height + r);
        else if (rock.getY() > height + r) rock.setY(-r);
    }
}
