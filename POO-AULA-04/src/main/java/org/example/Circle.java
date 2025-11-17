package org.example;

public class Circle extends Shape implements Mensuravel {
    double radius;

    public Circle(double radius) {
        super("Circulo", 0, "none");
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
        return "A forma " + getName()
                + " da cor " + color
                + " em " + getType() + " possui: "
                + getSides() + " lados e "
                + getRadius()+ " de raio";
    }
}
