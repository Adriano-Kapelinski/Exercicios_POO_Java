package org.example;

public class Square extends Shape {
    private double side;

    public Square(String name, int sides) {
        super(name, sides);
    }

    public double getSide() {
        return side;
    }
    public void setSide(int side) {
        this.side = side;
    }


    @Override
    public void describe() {
        super.describe();
        System.out.println("E cada lado do " + getName() +" possui " + side + "cm.");
        System.out.println();
    }
}
