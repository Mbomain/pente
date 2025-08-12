package grp2.geojobs.roof.model;

import java.util.function.Predicate;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public final class PlaneMembershipChecker implements Predicate<Point> {
  private final Plane plane;
  private double epsilon;

  @Override
  public boolean test(Point p) {
    var normal = plane.normal();
    var x = normal.getX() * p.getX();
    var y = normal.getY() * p.getY();
    var z = normal.getZ() * p.getZ();

    return (x + y + z + plane.adjustmentCst() == 0);
  }

  public boolean isNeighbour(Point p) {
    return plane.distanceToPoint(p) <= epsilon;
  }
}
