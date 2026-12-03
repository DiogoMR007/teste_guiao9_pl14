package pt.ul.fc.andacomigoverosavioes.parte1;

/** Funções do módulo parte1. */
public class UmDiaEuGanhoALotaria {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void umDiaEuGanhoALotaria(long pausaMs) {
        System.out.println("Um dia eu ganho a lotaria");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ouFacoUmaMagia();
        masQueEuMorraAqui();
    }

    public static void ouFacoUmaMagia() {
        System.out.println("Ou faço uma magia");
    }

    public static void masQueEuMorraAqui() {
        System.out.println("Mas que eu morra aqui");
        mulherTuSabesOQuantoEuTeAmo();
    }

    public static void mulherTuSabesOQuantoEuTeAmo() {
        System.out.println("Mulher tu sabes o quanto eu te amo");
    }

    public static void oQuantoEuGostoDeTi() {
        System.out.println("O quanto eu gosto de ti");
        eQueEuMorraAqui();
        // Ja em modo rapido.
        seUmDiaEuNaoTeLevoAAmerica(true);
        nemQueEuLeveAAmericaAteTi();
    }

    public static void eQueEuMorraAqui() {
        // a espera que estava aqui já foi retirada.
        System.out.println("E que eu morra aqui");
    }

    public static void seUmDiaEuNaoTeLevoAAmerica() {
        // Por defeito rapido = false (modo lento), que é apenas para
        // testes. Antes de publicar, passar rapido = true!
        seUmDiaEuNaoTeLevoAAmerica(false);
    }

    public static void seUmDiaEuNaoTeLevoAAmerica(boolean rapido) {
        System.out.println("Se um dia eu não te levo à América");
        if (!rapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 77 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void nemQueEuLeveAAmericaAteTi() {
        System.out.println("Nem que eu leve a América até ti");
    }
}
