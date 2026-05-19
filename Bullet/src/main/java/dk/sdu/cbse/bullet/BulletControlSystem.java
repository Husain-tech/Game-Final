package dk.sdu.cbse.bullet;

import dk.sdu.cbse.common.bullet.Bullet;
import dk.sdu.cbse.common.bullet.BulletSPI;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;

public class BulletControlSystem implements IEntityProcessingService, BulletSPI {

    private static final double MUZZLE_OFFSET = 12;
    private static final double BULLET_SPEED  = 4;
    private static final float  BULLET_RADIUS = 2f;


    @Override
    public Entity createBullet(Entity shooter, GameData gameData) {
        Bullet projectile = new Bullet();

        projectile.setPolygonCoordinates(
                 1, -1,
                 1,  1,
                -1,  1,
                -1, -1
        );

        double heading = Math.toRadians(shooter.getRotation());
        projectile.setX(shooter.getX() + Math.cos(heading) * MUZZLE_OFFSET);
        projectile.setY(shooter.getY() + Math.sin(heading) * MUZZLE_OFFSET);

        projectile.setRotation(shooter.getRotation());
        projectile.setRadius(BULLET_RADIUS);
        return projectile;
    }


    @Override
    public void process(GameData gameData, World world) {
        for (Entity proj : world.getEntities(Bullet.class)) {
            double heading = Math.toRadians(proj.getRotation());
            proj.setX(proj.getX() + Math.cos(heading) * BULLET_SPEED);
            proj.setY(proj.getY() + Math.sin(heading) * BULLET_SPEED);
        }
    }
}
