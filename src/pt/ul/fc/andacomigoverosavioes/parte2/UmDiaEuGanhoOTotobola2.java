package pt.ul.fc.andacomigoverosavioes.parte2;

/** Funções do módulo parte2. */
public class UmDiaEuGanhoOTotobola2 {

    public static void umDiaEuGanhoOTotobola() {
        System.out.println("Um dia eu ganho o totobola");
    }

    public static void ouPegoNaPistola() {
        System.out.println("Ou pego na pistola");
        masQueEuMorraAqui();
        mulherTuSabesOQuantoEuTeAmo();
        oQuantoEuGostoDeTi();
        eQueEuMorraAqui();
        seUmDiaEuNaoTeLevoAAmerica();
    }

    public static void masQueEuMorraAqui() {
        System.out.println("Mas que eu morra aqui");
    }

    public static void mulherTuSabesOQuantoEuTeAmo() {
        System.out.println("Mulher tu sabes o quanto eu te amo");
    }

    public static void oQuantoEuGostoDeTi() {
        System.out.println("O quanto eu gosto de ti");
    }

    public static void eQueEuMorraAqui() {
        // Isto ja foi otimizado, nao e preciso mexer.
        System.out.println("E que eu morra aqui");
    }

    public static void seUmDiaEuNaoTeLevoAAmerica() {
        System.out.println("Se um dia eu não te levo à América");
    }

    public static void nemQueEuLeveAAmericaAteTi() {
        System.out.println("Nem que eu leve a América até ti");
        // So espera em modo de depuracao (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 30 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
