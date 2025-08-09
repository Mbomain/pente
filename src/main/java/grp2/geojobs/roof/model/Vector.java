package grp2.geojobs.roof.model;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public final class Vector extends Point {
  public static final Vector ZERO = new Vector(0, 0, 0);

  public Vector(double x, double y, double z) {
    super(x, y, z);
  }

  public Vector(Point a, Point b) {
    super(b.getX() - a.getX(), b.getY() - a.getY(), b.getZ() - a.getZ());
  }

  public double alpha() {
    var rho = Math.sqrt(getX() * getX() + getY() * getY() + getZ() * getZ());
    return Math.asin(getZ() / rho);
  }

  public Vector normalize() {
    double len = length();
    if (len == 0) return ZERO;
    return new Vector(getX() / len, getY() / len, getZ() / len);
  }

  public double length() {
    return Math.sqrt(dotProduct(this));
  }

  public Vector scalarProduct(double scalar) {
    return new Vector(scalar * getX(), scalar * getY(), scalar * getZ());
  }

  public double dotProduct(Vector v) {
    return getX() * v.getX() + getY() * v.getY() + getZ() * v.getZ();
  }

  public Vector crossProduct(Vector v) {
    var x = getY() * v.getZ() - getZ() * v.getY();
    var y = getZ() * v.getX() - getX() * v.getZ();
    var z = getX() * v.getY() - getY() * v.getX();

    return new Vector(x, y, z);
  }

  public double angleWith(Vector other) {
    double d = dotProduct(other) / (length() * other.length());
    d = Math.max(-1.0, Math.min(1.0, d));
    return Math.acos(d);
  }
}
