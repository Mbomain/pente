package grp2.geojobs.roof.service;

import grp2.geojobs.roof.model.Point;
import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import org.json.JSONObject;
import org.json.JSONTokener;

public class GeoJsonReader implements Function<File, Set<Point>> {

  @Override
  public Set<Point> apply(File filePath) {
    Set<Point> points = new HashSet<>();

    try (FileReader reader = new FileReader(filePath)) {
      var geoJSON = new JSONObject(new JSONTokener(reader));
      var features = geoJSON.getJSONArray("features");

      for (int i = 0; i < features.length(); i++) {
        var feature = features.getJSONObject(i);
        var geometry = feature.getJSONObject("geometry");
        var coords = geometry.getJSONArray("coordinates");

        if (coords.length() >= 3) {
          var p = new Point(coords.getDouble(0), coords.getDouble(1), coords.getDouble(2));
          points.add(p);
        }
      }
    } catch (IOException e) {
      throw new UncheckedIOException("GeoJSON could not be found :", e);
    }

    return points;
  }
}
