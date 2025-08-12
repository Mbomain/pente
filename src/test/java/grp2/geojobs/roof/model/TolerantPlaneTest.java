package grp2.geojobs.roof.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;
import org.junit.jupiter.api.Test;

class TolerantPlaneTest {
  @Test
  void should_get_the_correct_centroid() {
    var pointCloud =
        Set.of(new Point(0, 0, 0), new Point(1, 1, 1), new Point(-1, 0, -1), new Point(0, 3, 0));
    var expected = new Point(0, 1, 0);
    var actual = TolerantPlane.getCentroid(pointCloud);

    assertEquals(expected, actual);
  }
}
