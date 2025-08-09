package grp2.geojobs.roof.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@AllArgsConstructor
@EqualsAndHashCode
@Getter
public sealed class Point permits Vector {
  private final double x;
  private final double y;
  private final double z;

  public double distance(Point p) {
    return Math.sqrt(squaredDistance(p));
  }

  public double squaredDistance(Point p) {
    double dx = p.getX() - x;
    double dy = p.getY() - y;
    double dz = p.getZ() - z;

    return dx * dx + dy * dy + dz * dz;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ", " + z + ")";
  }
}
