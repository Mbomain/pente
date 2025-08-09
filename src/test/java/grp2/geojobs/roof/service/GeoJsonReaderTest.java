package grp2.geojobs.roof.service;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Test;

class GeoJsonReaderTest {
  private final GeoJsonReader subject = new GeoJsonReader();

  @Test
  void should_be_able_to_get_set_of_points_from_geoJson() throws URISyntaxException {
    var resource = getClass().getResource("/data/roof0.geojson");
    assertNotNull(resource);
    var file = new File(resource.toURI());

    var actual = subject.apply(file);

    assertFalse(actual.isEmpty());
  }
}
