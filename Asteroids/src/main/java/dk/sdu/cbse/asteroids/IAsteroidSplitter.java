package dk.sdu.cbse.asteroids;

import dk.sdu.CommonAsteroids.Asteroids;
import dk.sdu.CommonAsteroids.SplitAsteroids;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;

import java.util.Random;

public class IAsteroidSplitter implements SplitAsteroids {

    private static final double MIN_RADIUS    = 5.0;
    private static final double SHRINK_FACTOR = 1.5;
    private static final int    MIN_FRAGMENTS = 2;
    private static final int    MAX_FRAGMENTS = 3;
    private static final double FRAG_SPEED_MIN = 50.0;
    private static final double FRAG_SPEED_MAX = 100.0;

    private static final Random rng = new Random();

    @Override
    public void createSplitAsteroid(Entity original, World world, GameData gameData) {
        if (!(original instanceof Asteroids)) return;

        double parentRadius = original.getRadius();

        if (parentRadius <= MIN_RADIUS) {
            world.removeEntity(original);
            return;
        }

        double childRadius = parentRadius / SHRINK_FACTOR;
        double cx          = original.getX();
        double cy          = original.getY();

        int fragmentCount  = MIN_FRAGMENTS + rng.nextInt(MAX_FRAGMENTS - MIN_FRAGMENTS + 1);

        for (int i = 0; i < fragmentCount; i++) {
            world.addEntity(buildFragment(cx, cy, parentRadius, childRadius));
        }

        world.removeEntity(original);
    }


    private Asteroids buildFragment(double cx, double cy, double parentRadius, double childRadius) {
        Asteroids piece = new Asteroids();
        piece.setRadius((float) childRadius);

        float poly = (float) childRadius;
        piece.setPolygonCoordinates(
                 poly, -poly,
                -poly, -poly,
                -poly,  poly,
                 poly,  poly
        );

        double offsetX = (rng.nextDouble() - 0.5) * parentRadius * 1.5;
        double offsetY = (rng.nextDouble() - 0.5) * parentRadius * 1.5;
        piece.setX(cx + offsetX);
        piece.setY(cy + offsetY);

        piece.setRotation(rng.nextDouble() * 360.0);
        double heading = Math.atan2(offsetY, offsetX);
        double speed   = FRAG_SPEED_MIN + rng.nextDouble() * (FRAG_SPEED_MAX - FRAG_SPEED_MIN);
        piece.setDx(Math.cos(heading) * speed);
        piece.setDy(Math.sin(heading) * speed);

        return piece;
    }
}
