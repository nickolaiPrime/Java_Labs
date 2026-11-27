package ru.Borisov.geometry;

import java.util.Objects;

public class Point3D extends Point {
    private int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Point3D)) return false;
        Point3D point = (Point3D) other;
        return getX() == point.getX() && getY() == point.getY() && z == point.z;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY(), z);
    }

    @Override
    public Point3D clone() {
        return new Point3D(getX(), getY(), z);
    }

    @Override
    public String toString() {
        return "{" + getX() + "; " + getY() + "; " + z + "}";
    }
}
