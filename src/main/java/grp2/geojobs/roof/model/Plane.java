package grp2.geojobs.roof.model;

public record Plane(Vector normal, double adjustmentCst) {

  public static Plane make(Point a, Point b, Point c) {
    var ab = new Vector(a, b);
    var ac = new Vector(a, c);
    var normal = ab.crossProduct(ac);

    return fromNormalAndPoint(normal, a);
  }

  public static Plane fromNormalAndPoint(Vector normal, Point p) {
    double cst = -(normal.getX() * p.getX() + normal.getY() * p.getY() + normal.getZ() * p.getZ());
    return new Plane(normal, cst);
  }
}
