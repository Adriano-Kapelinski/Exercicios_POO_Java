package org.aula.shapes;

public abstract class Shape {
    protected String name;
    protected int sides;
    protected String color;

    public Shape(String name, int sides, String color) {
        this.name = name;
        this.sides = sides;
        this.color = color;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getSides() {
        return sides;
    }
    public void setSides(int sides) {
        this.sides = sides;
    }
    public String getColor() {
        return color;
    }
    public static String type() {
        return "2D";
    }
    public String getType() {
        return type();
    }



    public void setColor(String color) {
        this.color = color;
    }

    public void setColor(int r, int g, int b) {
        this.color = "rgb(" + r + "," + g + "," + b + ")";
    }


    public abstract String describe();

    public static final double PI = 3.141592653589793;
}
