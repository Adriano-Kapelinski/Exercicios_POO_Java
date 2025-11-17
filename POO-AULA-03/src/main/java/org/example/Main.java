package org.example;

public class Main {
    public static void main(String[] args) {
        Square quadradinho = new Square(4);
        Circle circulo = new Circle(3);


        System.out.println(quadradinho.describe());
        System.out.println(circulo.describe());

    }
}
