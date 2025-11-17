package org.example;

public class Circle extends Shape {
    private double radius;

    public Circle(String name, int sides) {
        super(name, sides);
    }

    public double getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }

    @Override
    public void describe() {
        super.describe();
        System.out.println("E o raio do " + getName() +" possui " + radius + "cm.");
        System.out.println();
    }
}
