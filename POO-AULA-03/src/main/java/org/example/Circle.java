package org.example;

public class Circle extends Shape implements Mensuravel {
    double radius;

    public Circle(double radius) {
        super("Circulo", 0);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String describe() {
        return "A forma " + getName() + " do tipo " + getType() + " possui: " + getSides() + " lados, " + getRadius()+ " de raio e área de " + area();
    }
}
