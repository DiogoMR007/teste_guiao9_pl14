package pt.ul.fc.andacomigoverosavioes.parte1;

import pt.ul.fc.andacomigoverosavioes.parte2.UmDiaEuGanhoOTotobola2;

/** Funções do módulo parte1. */
public class UmDiaEuGanhoOTotobola {

    public static void umDiaEuGanhoOTotobola() {
        // TODO: rever se este passo é mesmo necessário...
        System.out.println("Um dia eu ganho o totobola");
    }

    public static void ouPegoNaPistola() {
        System.out.println("Ou pego na pistola");
    }

    public static void masQueEuMorraAqui() {
        System.out.println("Mas que eu morra aqui");
    }

    public static void mulherTuSabesOQuantoEuTeAmo() {
        System.out.println("Mulher tu sabes o quanto eu te amo");
    }

    public static void oQuantoEuGostoDeTi() {
        System.out.println("O quanto eu gosto de ti");
        eQueEuMorraAqui();
    }

    public static void eQueEuMorraAqui() {
        System.out.println("E que eu morra aqui");
        seUmDiaEuNaoTeLevoALua();
        nemQueEuRoubeALuaSoPraTi();
    }

    public static void seUmDiaEuNaoTeLevoALua() {
        System.out.println("Se um dia eu não te levo à lua");
        // Esta espera serve para simular uma carga muito grande. Retirar antes de ir para
        // producao. Sem isso, o programa fica super lento..!
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void nemQueEuRoubeALuaSoPraTi() {
        System.out.println("Nem que eu roube a lua só p'ra ti");
        UmDiaEuGanhoOTotobola2.umDiaEuGanhoOTotobola();
        UmDiaEuGanhoOTotobola2.ouPegoNaPistola();
    }
}
