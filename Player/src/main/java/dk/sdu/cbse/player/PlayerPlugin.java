package dk.sdu.cbse.player;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IGamePluginService;

public class PlayerPlugin implements IGamePluginService {

    private static final int COLLISION_R = 8;

    private Entity ship;

    public PlayerPlugin() {
    }

    @Override
    public void start(GameData gameData, World world) {
        ship = buildShip(gameData);
        world.addEntity(ship);
    }

    @Override
    public void stop(GameData gameData, World world) {
        world.removeEntity(ship);
    }

    private Entity buildShip(GameData gameData) {
        Player p = new Player();
        p.setPolygonCoordinates(-5, -5, 10, 0, -5, 5);
        p.setX(gameData.getDisplayHeight() / 2);
        p.setY(gameData.getDisplayWidth()  / 2);
        p.setRadius(COLLISION_R);
        return p;
    }
}
