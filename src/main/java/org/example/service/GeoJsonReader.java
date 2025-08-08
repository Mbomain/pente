package org.example.service;

import java.io.File;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import org.example.model.Point;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

public class GeoJsonReader implements Function<File, Set<Point>> {

  @Override
  public Set<Point> apply(File filePath) {
    Set<Point> points = new HashSet<>();

    try (FileReader reader = new FileReader(filePath)) {
      JSONObject geoJSON = new JSONObject(new JSONTokener(reader));
      JSONArray features = geoJSON.getJSONArray("features");

      for (int i = 0; i < features.length(); i++) {
        JSONObject feature = features.getJSONObject(i);
        JSONObject geometry = feature.getJSONObject("geometry");
        JSONArray coords = geometry.getJSONArray("coordinates");

        if (coords.length() >= 3) {
          double x = coords.getDouble(0);
          double y = coords.getDouble(1);
          double z = coords.getDouble(2);
          points.add(new Point(x, y, z));
        }
      }

    } catch (Exception e) {
      throw new RuntimeException(e);
    }

    return points;
  }
}
