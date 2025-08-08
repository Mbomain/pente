package org.example.model;

import java.util.List;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Plane {
  private List<Point> points;
  private Double slope;
}
