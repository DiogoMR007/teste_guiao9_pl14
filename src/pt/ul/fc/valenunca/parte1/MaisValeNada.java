package pt.ul.fc.valenunca.parte1;

import pt.ul.fc.valenunca.parte2.MaisValeNuncaMaisCrescer;
import pt.ul.fc.valenunca.parte2.TocaAAprender;

/** Funções do módulo parte1. */
public class MaisValeNada {

    public static void maisValeNada() {
        System.out.println("Mais vale nada");
    }

    public static void nuncaMaisQuerer() {
        System.out.println("Nunca mais querer");
    }

    public static void maisValeNuncaMaisCrescer() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Mais vale nunca mais crescer");
        ficasAAprender();
    }

    public static void ficasAAprender() {
        System.out.println("Ficas a aprender");
    }

    public static void maisValeNunca() {
        System.out.println("Mais vale nunca");
    }

    public static void nuncaMaisSaber() {
        System.out.println("Nunca mais saber");
    }

    public static void maisValeNada2() {
        System.out.println("Mais vale nada");
        NuncaMaisBeber.nuncaMaisBeber();
        NuncaMaisBeber.maisValeNuncaMaisCrescer();
        NuncaMaisBeber.maisValeNunca();
        NuncaMaisBeber.maisValeNada();
        NuncaMaisBeber.nuncaEscolher();
        MaisValeNuncaMaisCrescer.nuncaMaisSaber();
        TocaAAprender.maisValeNuncaMaisCrescer();
    }
}
