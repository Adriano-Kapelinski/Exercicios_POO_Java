package org.example;

public class Forma {

    private String nome;
    private int lados;

    public Forma(String nome, int lados) {
        this.nome = nome;
        this.lados = lados;
    }

    public void apresentar(){
        System.out.println("Em 2D, a forma de um "+ nome + " possue "+ lados + " lados.");
    }
}
