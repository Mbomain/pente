package grp2.geojobs.roof.model;

import grp2.geojobs.roof.exception.NotImplementedException;
import java.util.Set;

public record TolerantPlane(Plane plane, double thickness) {

  public static TolerantPlane make(Set<Point> pointCould) {
    throw new NotImplementedException("Not implemented yet");
  }

  public static Set<Point> getNeighbours(Set<Point> pointCould) {
    throw new NotImplementedException("Not implemented yet");
  }

  public static Point getCentroid(Set<Point> pointCould) {
    double x = 0;
    double y = 0;
    double z = 0;
    int n = pointCould.size();

    for (Point p : pointCould) {
      x += p.getX();
      y += p.getY();
      z += p.getZ();
    }
    return new Point(x / n, y / n, z / n);
  }
}
