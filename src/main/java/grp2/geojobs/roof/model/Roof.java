package grp2.geojobs.roof.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Roof {
  List<TolerantPlane> planes;
}
