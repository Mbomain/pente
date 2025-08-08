package org.example.model;

public record Point(double x, double y, double z) {

  public double distance(Point p) {
    return Math.sqrt(squaredDistance(p));
  }

  public double squaredDistance(Point p) {
    double dx = p.x() - x;
    double dy = p.y() - y;
    double dz = p.z() - z;

    return dx * dx + dy * dy + dz * dz;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ", " + z + ")";
  }
}
