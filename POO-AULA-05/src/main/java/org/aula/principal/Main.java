package org.aula.principal;

import org.aula.exception.InvalidShapeException;
import org.aula.shapes.Circle;
import org.aula.interfaces.Mensuravel;
import org.aula.shapes.Square;

public class Main {
    public static void main(String[] args) throws InvalidShapeException {

        try {
            Square quadradinho = new Square(6);
            Circle circulo = new Circle(1.4);

            quadradinho.setColor("12, 10, 150");
            circulo.setColor("red");

            System.out.println(quadradinho.describe());
            System.out.println(circulo.describe());


            Mensuravel formas[] = { quadradinho, circulo };
            for (Mensuravel forma : formas) {
                System.out.println("Área = " + forma.area());
            }

        } catch (InvalidShapeException e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }
}
