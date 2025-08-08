package org.example.model;

import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class Plane {
    private List<Point> points;
    private Double slope;
}
