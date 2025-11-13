package org.example;

public class SquareToCircle implements Square{

    private Circle circle;

    public SquareToCircle(Circle circle) {
        this.circle = circle;
    }

    @Override
    public float CalculateArea() {
        return (float) (Math.PI * Math.pow(circle.getRadius(), 2));
    }
}
