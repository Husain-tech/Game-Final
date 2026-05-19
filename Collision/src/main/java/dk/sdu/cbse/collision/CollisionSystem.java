package dk.sdu.cbse.collision;

import dk.sdu.cbse.common.bullet.Bullet;
import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;

import dk.sdu.CommonAsteroids.Asteroids;
import dk.sdu.CommonAsteroids.SplitAsteroids;
import dk.sdu.CommonScore.ScoreService;

import dk.sdu.cbse.common.services.IPostEntityProcessingService;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;


public class CollisionSystem implements IPostEntityProcessingService {

    private static final int POINTS_ENEMY    = 200;
    private static final int POINTS_ASTEROID = 100;

    private final SplitAsteroids splitter = ServiceLoader
            .load(SplitAsteroids.class)
            .findFirst()
            .orElse((ast, w, gd) -> {});

    private final ScoreService scoreboard = ServiceLoader
            .load(ScoreService.class)
            .findFirst()
            .orElse(new ScoreService() {
                public void add(int amount) {}
                public int getScore()       { return 0; }
                public void reset()         {}
            });

    @Override
    public void process(GameData gameData, World world) {
        List<Entity> shots    = entitiesNamed(world, "Bullet");
        List<Entity> ships    = entitiesNamed(world, "Player");
        List<Entity> hostiles = entitiesNamed(world, "Enemy");
        List<Entity> rocks    = new ArrayList<>(world.getEntities(Asteroids.class));

        for (Entity shot : shots) {
            for (Entity foe : hostiles) {
                if (hit(shot, foe)) {
                    world.removeEntity(shot);
                    world.removeEntity(foe);
                    scoreboard.add(POINTS_ENEMY);
                    break;
                }
            }
        }

        for (Entity shot : shots) {
            for (Entity ship : ships) {
                if (hit(shot, ship)) {
                    world.removeEntity(shot);
                    break;
                }
            }
        }

        for (Entity shot : shots) {
            for (Entity rock : rocks) {
                if (hit(shot, rock)) {
                    world.removeEntity(shot);
                    splitter.createSplitAsteroid(rock, world, gameData);
                    world.removeEntity(rock);
                    scoreboard.add(POINTS_ASTEROID);
                    break;
                }
            }
        }

        for (Entity ship : ships) {
            for (Entity foe : hostiles) {
                if (hit(ship, foe)) {
                    world.removeEntity(ship);
                    world.removeEntity(foe);
                    break;
                }
            }
        }

        for (Entity ship : ships) {
            for (Entity rock : rocks) {
                if (hit(ship, rock)) {
                    world.removeEntity(ship);
                    splitter.createSplitAsteroid(rock, world, gameData);
                    world.removeEntity(rock);
                    break;
                }
            }
        }

        for (Entity foe : hostiles) {
            for (Entity rock : rocks) {
                if (hit(foe, rock)) {
                    world.removeEntity(foe);
                    break;
                }
            }
        }
    }


    private List<Entity> entitiesNamed(World world, String simpleName) {
        List<Entity> result = new ArrayList<>();
        for (Entity e : world.getEntities()) {
            if (simpleName.equals(e.getClass().getSimpleName())
                    || simpleName.equals(e.getType())) {
                result.add(e);
            }
        }
        return result;
    }

    private boolean hit(Entity a, Entity b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return Math.hypot(dx, dy) < (a.getRadius() + b.getRadius());
    }
}
