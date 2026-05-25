package org.example.models;

public final class RightTriangle extends Triangle {
    public RightTriangle(double a, double b, double c) {
        super(a, b, c);
        if (!isRight()) {
            throw new IllegalArgumentException("Треугольник не является прямоугольным");
        }
    }

    private boolean isRight() {
        double[] sides = {a, b, c};
        java.util.Arrays.sort(sides);
        return Math.abs(sides[2] * sides[2] - sides[0] * sides[0] - sides[1] * sides[1]) < 1e-9;
    }
}