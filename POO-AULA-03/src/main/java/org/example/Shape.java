package org.example;

public abstract class Shape {
    protected String name;
    protected int sides;

    public Shape(String name, int sides) {
        this.name = name;
        this.sides = sides;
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

    public static String type() {
        return "2D";
    }

    public String getType() {
        return type();
    }

    public abstract String describe();
}
