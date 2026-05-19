package dk.sdu.cbse.common.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {

    private World world;

    @BeforeEach
    void setUp() {
        world = new World();
    }

    @Test
    void addReturnsTheEntityId() {
        Entity e = new Entity();
        String id = world.addEntity(e);
        assertEquals(e.getID(), id);
    }

    @Test
    void getEntityFindsByStringId() {
        Entity e = new Entity();
        world.addEntity(e);
        assertSame(e, world.getEntity(e.getID()));
    }

    @Test
    void getEntityReturnsNullForMissingId() {
        assertNull(world.getEntity("not-a-real-id"));
    }

    @Test
    void removeByIdRemovesEntity() {
        Entity e = new Entity();
        world.addEntity(e);
        world.removeEntity(e.getID());
        assertNull(world.getEntity(e.getID()));
    }

    @Test
    void removeByEntityRemovesEntity() {
        Entity e = new Entity();
        world.addEntity(e);
        world.removeEntity(e);
        assertNull(world.getEntity(e.getID()));
    }

    @Test
    void getEntitiesByClassFiltersByExactType() {
        SubEntity child = new SubEntity();
        Entity     base  = new Entity();
        world.addEntity(child);
        world.addEntity(base);

        List<SubEntity> subs = world.getEntities(SubEntity.class);
        assertEquals(1, subs.size());
        assertSame(child, subs.get(0));
    }

    @Test
    void getEntitiesReturnsEverything() {
        world.addEntity(new Entity());
        world.addEntity(new Entity());
        world.addEntity(new Entity());
        assertEquals(3, world.getEntities().size());
    }


    /** Small subclass used to verify class-based filtering. */
    private static class SubEntity extends Entity {
    }
}
