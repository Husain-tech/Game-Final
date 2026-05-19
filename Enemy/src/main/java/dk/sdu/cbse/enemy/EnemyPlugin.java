package dk.sdu.cbse.enemy;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IGamePluginService;

import java.util.Random;

public class EnemyPlugin implements IGamePluginService {

    private static final int  WAVE_SIZE      = 5;
    private static final int  COLLISION_R    = 8;
    private static final int  TRIANGLE_TIP_Y = -8;
    private static final int  TRIANGLE_W     =  6;
    private static final int  TRIANGLE_H     =  6;

    private final Random rng = new Random();

    @Override
    public void start(GameData gameData, World world) {
        for (int i = 0; i < WAVE_SIZE; i++) {
            world.addEntity(spawn(gameData));
        }
    }

    @Override
    public void stop(GameData gameData, World world) {
        world.getEntities(Enemy.class).forEach(world::removeEntity);
    }


    private Enemy spawn(GameData gd) {
        Enemy foe = new Enemy();
        foe.setType("Enemy");

        foe.setPolygonCoordinates(
                0,             TRIANGLE_TIP_Y,
                TRIANGLE_W,    TRIANGLE_H,
                -TRIANGLE_W,   TRIANGLE_H
        );

        foe.setX(rng.nextDouble() * gd.getDisplayWidth());
        foe.setY(rng.nextDouble() * gd.getDisplayHeight());

        double headingDeg = rng.nextDouble() * 360.0;
        foe.setRotation(headingDeg);

        double headingRad = Math.toRadians(headingDeg);
        foe.setDx((float) (Math.cos(headingRad) * Enemy.SPEED));
        foe.setDy((float) (Math.sin(headingRad) * Enemy.SPEED));

        foe.setRadius(COLLISION_R);
        return foe;
    }
}
