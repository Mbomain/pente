import org.example.service.CalculatePlaneAndSlope;
import org.example.service.ReadGeoJson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CalculateSlopeTest {

    @Test
    void read_calculate_slope(){
        var points = ReadGeoJson.apply(); // TODO : add the geojson file

        assertNotNull(points);

        var planes = CalculatePlaneAndSlope.apply(points);

        assertEquals(3, planes.size());
    }
}
