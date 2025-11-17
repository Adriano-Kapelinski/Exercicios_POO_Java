package org.example;

public class Main {
    public static void main(String[] args) {
    Square quadrado = new Square("Quadrado", 4);
    Circle circle = new Circle("Circulo", 0);

    quadrado.setSide(10);
    circle.setRadius(6);


    quadrado.describe();
    circle.describe();
    }
}
