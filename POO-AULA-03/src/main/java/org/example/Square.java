package org.example;

public class Square extends Shape implements Mensuravel {
    double side;

    public Square(double side) {
        super("Quadrado", 4);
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
        return "A forma " + getName() + " do tipo " + getType() + " possui: " + getSides() + " lados, " + getSide()+ "cm em um de seus lados e área final de = " + area();
    }
}
