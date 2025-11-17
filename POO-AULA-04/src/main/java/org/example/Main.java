package org.example;

public class Main {
    public static void main(String[] args) {
        Square quadradinho = new Square(5);
        Circle circulo = new Circle(1);

        quadradinho.setColor("12, 10, 150");
        circulo.setColor("red");

        System.out.println(quadradinho.describe());
        System.out.println(circulo.describe());

        Mensuravel formas[] = { quadradinho, circulo };

        for (Mensuravel forma : formas) {
            System.out.println("Área = " + forma.area());
        }
    }
}
