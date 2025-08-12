package grp2.geojobs.roof.model;

import static org.junit.jupiter.api.Assertions.*;

import grp2.geojobs.roof.exception.NotImplementedException;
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

  @Test
  void should_get_the_neighbours() {
    // ToleratePlane::getNeighbours not implemented yet
    Set<Point> pointCloud = Set.of();
    assertThrows(NotImplementedException.class, () -> TolerantPlane.getNeighbours(pointCloud));
  }

  @Test
  void should_make_tolerate_plane_correctly() {
    // ToleratePlane::make not implemented yet
    Set<Point> pointCloud = Set.of();
    assertThrows(NotImplementedException.class, () -> TolerantPlane.make(pointCloud));
  }
}
