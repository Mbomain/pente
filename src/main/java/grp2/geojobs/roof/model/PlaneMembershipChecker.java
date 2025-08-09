package grp2.geojobs.roof.model;

import java.util.function.Predicate;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class PlaneMembershipChecker implements Predicate<Point> {
  private final Plane plane;

  @Override
  public boolean test(Point p) {
    var normal = plane.normal();
    var x = normal.getX() * p.getX();
    var y = normal.getY() * p.getY();
    var z = normal.getZ() * p.getZ();

    return (x + y + z + plane.adjustmentCst() == 0);
  }
}
