package org.example;

public class Shape {
    private String name;
    private int sides;

    public Shape(String name, int sides) {
        this.name = name;
        this.sides = sides;
    }

    public static String type() {
        return "2D";
    }

    public String getName() {
        return name;
    }
    public int getSides() {
        return sides;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setSides(int sides) {
        this.sides = sides;
    }


    public void describe(){
        System.out.println("A forma geometrica  " + name + " em " + type() + ",possui " + sides + " lados");
    }
}


