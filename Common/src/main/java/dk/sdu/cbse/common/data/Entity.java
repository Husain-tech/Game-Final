package dk.sdu.cbse.common.data;

import java.io.Serializable;
import java.util.UUID;

public class Entity implements Serializable {

    private final UUID id = UUID.randomUUID();
    private String     type;

    private double[]   shape;
    private double     x;
    private double     y;
    private double     rotation;
    private double     radius;

    private double     dx;
    private double     dy;


    public String getID() {
        return id.toString();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public void setPolygonCoordinates(double... coordinates) {
        this.shape = coordinates;
    }

    public double[] getPolygonCoordinates() {
        return shape;
    }


    public double getX()                  { return x; }
    public void   setX(double x)          { this.x = x; }

    public double getY()                  { return y; }
    public void   setY(double y)          { this.y = y; }

    public double getRotation()           { return rotation; }
    public void   setRotation(double r)   { this.rotation = r; }

    public double getRadius()             { return radius; }
    public void   setRadius(float r)      { this.radius = r; }


    public double getDx()                 { return dx; }
    public void   setDx(double dx)        { this.dx = dx; }

    public double getDy()                 { return dy; }
    public void   setDy(double dy)        { this.dy = dy; }


    public double getRadians() {
        return Math.toRadians(rotation);
    }

    public double getMaxSpeed() {
        return 10;
    }

    public boolean getDeath() {
        return false;
    }
}
