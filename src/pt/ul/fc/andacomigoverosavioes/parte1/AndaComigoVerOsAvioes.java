package pt.ul.fc.andacomigoverosavioes.parte1;

import pt.ul.fc.andacomigoverosavioes.parte2.UmDiaEuGanhoOTotobola2;

/** Funções do módulo parte1. */
public class AndaComigoVerOsAvioes {

    public static void andaComigoVerOsAvioes() {
        System.out.println("Anda comigo ver os aviões");
    }

    public static void levantarVoo() {
        System.out.println("Levantar voo");
        aRasgarAsNuvens();
        AndaComigoVerOsAutomoveis.andaComigoVerOsAutomoveis();
        AndaComigoVerOsAutomoveis.aAvenida();
        UmDiaEuGanhoOTotobola.mulherTuSabesOQuantoEuTeAmo();
        UmDiaEuGanhoOTotobola.oQuantoEuGostoDeTi();
        UmDiaEuGanhoOTotobola2.nemQueEuLeveAAmericaAteTi();
    }

    public static void aRasgarAsNuvens() {
        System.out.println("A rasgar as nuvens");
        rasgarOCeu();
        // Atencao: Este atraso só foi posto para testes. Se alguém se esquecer de mudar para 0
        // antes de correr o código, vai tornar o programa super lento...
        UmDiaEuGanhoALotaria.umDiaEuGanhoALotaria(10_000);
        UmDiaEuGanhoALotaria.oQuantoEuGostoDeTi();
    }

    public static void rasgarOCeu() {
        System.out.println("Rasgar o céu");
        andaComigoAoPortoDeLeixoes();
        rasgarOMar();
    }

    public static void andaComigoAoPortoDeLeixoes() {
        System.out.println("Anda comigo ao porto de Leixões");
        verOsNavios();
        aLevantarFerro();
    }

    public static void verOsNavios() {
        // tODO: rever se este passo e mesmo necessario.
        System.out.println("Ver os navios");
    }

    public static void aLevantarFerro() {
        System.out.println("A levantar ferro");
    }

    public static void rasgarOMar() {
        System.out.println("Rasgar o mar");
    }
}
