package grp2.geojobs.roof.model;

import static java.lang.Math.PI;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VectorTest {

  @Test
  void should_give_right_angle_between_unit_vectors_of_cartesian_ref() {
    var e_x = new Vector(1, 0, 0);
    var e_y = new Vector(0, 1, 0);

    var expected = PI / 2;
    var actual = e_x.angleWith(e_y);

    assertEquals(expected, actual);
  }

  @Test
  void should_give_half_right_angle() {
    var v = new Vector(1, 0, 1);
    var expected = 0.7853981633974482d; // PI / 4
    var actual = v.alpha();
    assertEquals(expected, actual);
  }
}
