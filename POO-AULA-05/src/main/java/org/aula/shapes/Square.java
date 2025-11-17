package org.aula.shapes;

import org.aula.interfaces.Mensuravel;
import org.aula.exception.InvalidShapeException;

public class Square extends Shape implements Mensuravel {

    double side;

    public Square(double side) throws InvalidShapeException {
        super("Quadrado", 4, "none");
        if (side <= 0) {
            throw new InvalidShapeException("Lado do quadrado deve ser positivo.");
        }
        this.side = side;
    }

    public double getSide() {
        return side;
    }
    public void setSide(double side) {
        this.side = side;
    }

    @Override
    public double area(){
        return side * side;
    }

    @Override
    public String describe(){
        return "A forma " + getName()
                + " da cor " + color
                + " em " + getType() + " possui: "
                + getSides() + " lados e "
                + getSide()+ "cm de lado." ;
    }

}
