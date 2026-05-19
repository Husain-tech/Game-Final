package dk.sdu.cbse.common.data;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntityTest {

    @Test
    void newEntityHasUniqueId() {
        Entity a = new Entity();
        Entity b = new Entity();
        assertNotNull(a.getID());
        assertNotNull(b.getID());
        assertNotEquals(a.getID(), b.getID(), "Two entities must not share the same id");
    }

    @Test
    void positionAndVelocityRoundTrip() {
        Entity e = new Entity();
        e.setX(100);
        e.setY(50);
        e.setDx(2.5);
        e.setDy(-1.25);

        assertEquals(100.0, e.getX(), 0.0001);
        assertEquals( 50.0, e.getY(), 0.0001);
        assertEquals(  2.5, e.getDx(), 0.0001);
        assertEquals(-1.25, e.getDy(), 0.0001);
    }

    @Test
    void rotationAndRadiansAreInSync() {
        Entity e = new Entity();
        e.setRotation(180);
        assertEquals(180.0, e.getRotation(), 0.0001);
        assertEquals(Math.PI, e.getRadians(), 0.0001);
    }

    @Test
    void polygonCoordinatesArePreserved() {
        Entity e = new Entity();
        e.setPolygonCoordinates(0, -8, 6, 6, -6, 6);
        assertArrayEquals(new double[]{0, -8, 6, 6, -6, 6}, e.getPolygonCoordinates());
    }

    @Test
    void typeIsMutable() {
        Entity e = new Entity();
        assertNull(e.getType());
        e.setType("Enemy");
        assertEquals("Enemy", e.getType());
    }

    @Test
    void deathDefaultsToFalseOnBaseClass() {
        Entity e = new Entity();
        assertFalse(e.getDeath());
    }
}
