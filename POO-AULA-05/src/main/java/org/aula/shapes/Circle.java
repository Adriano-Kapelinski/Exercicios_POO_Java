package org.aula.shapes;

import org.aula.exception.InvalidShapeException;
import org.aula.interfaces.Mensuravel;

public class Circle extends Shape implements Mensuravel {
    double radius;

    public Circle(double radius) throws InvalidShapeException {
        super("Circulo", 0, "none");
        if (radius <= 0) {
            throw new InvalidShapeException("Raio do círculo deve ser positivo.");
        }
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
        return PI * radius * radius;
    }

    @Override
    public String describe() {
        return "A forma " + getName()
                + " da cor " + color
                + " em " + getType() + " possui: "
                + getSides() + " lados e "
                + getRadius()+ "cm de raio";
    }
}
