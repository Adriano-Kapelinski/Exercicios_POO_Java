package org.example;

public class Main {
    public static void main(String[] args) {
        Forma  f1 = new Forma("Circulo", 0);
        Forma  f2 = new Forma("Triangulo", 3);
        Forma  f3 = new Forma("Quadrado", 4);
        Forma  f4 = new Forma("Retangulo", 4);
        Forma  f5 = new Forma("Pentagono", 5);
        Forma  f6 = new Forma("Decagono", 10);
        Forma  f7 = new Forma("Icosagono", 20);

        f1.apresentar();
        f2.apresentar();
        f3.apresentar();
        f4.apresentar();
        f5.apresentar();
        f6.apresentar();
        f7.apresentar();
    }
}
