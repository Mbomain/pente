package grp2.geojobs.roof.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PlaneMembershipCheckerTest {
  private final Point A = new Point(1, -2, 2);
  private final Point B = new Point(-1, -3, 1);
  private final Point C = new Point(1, -1, 2);
  private final Plane PLANE = Plane.make(A, B, C);
  private final PlaneMembershipChecker TESTER = new PlaneMembershipChecker(PLANE, 1);

  @Test
  void check_if_a_b_and_c_are_part_of_plan() {

    var actualA = TESTER.test(A);
    var actualB = TESTER.test(B);
    var actualC = TESTER.test(C);

    assertTrue(actualA);
    assertTrue(actualB);
    assertTrue(actualC);
  }

  @Test
  void check_a_point_out_side_the_plan() {
    var p = new Point(0, 0, 1);
    var actual = TESTER.test(p);

    assertFalse(actual);
  }

  @Test
  void check_neighbour_hoods() {
    var p = new Point(1.1, -2, 1.8);
    var actual = TESTER.isNeighbour(p);

    assertTrue(actual);
  }
}
