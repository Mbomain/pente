package grp2.geojobs.roof.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import grp2.geojobs.roof.model.Plane;
import grp2.geojobs.roof.model.Point;
import grp2.geojobs.roof.model.Vector;
import org.junit.jupiter.api.Test;

class PlaneTest {
  @Test
  void should_give_correct_plan() {
    var expectedNormal = new Vector(-1, -1, -1);
    var expected = new Plane(expectedNormal, 2);

    var a = new Point(1, 0, 1);
    var b = new Point(0, 1, 1);
    var c = new Point(1, 1, 0);
    var actual = Plane.make(a, b, c);

    assertEquals(expectedNormal, actual.normal());
    assertEquals(expected.adjustmentCst(), actual.adjustmentCst());
  }
}
