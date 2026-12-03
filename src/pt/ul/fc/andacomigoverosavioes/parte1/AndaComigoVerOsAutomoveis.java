package pt.ul.fc.andacomigoverosavioes.parte1;

/** Funções do módulo parte1. */
public class AndaComigoVerOsAutomoveis {

    public static void andaComigoVerOsAutomoveis() {
        System.out.println("Anda comigo ver os automóveis");
    }

    public static void aAvenida() {
        System.out.println("À avenida");
        // pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        aRasgarAsCurvas();
        queimarPneus();
    }

    public static void aRasgarAsCurvas() {
        System.out.println("A rasgar as curvas");
    }

    public static void queimarPneus() {
        System.out.println("Queimar pneus");
        umDiaVamosVerOsFoguetoes();
    }

    public static void umDiaVamosVerOsFoguetoes() {
        System.out.println("Um dia vamos ver os foguetões");
        levantarVoo();
        // Pausa curta, não faz mal!
        aRasgarAsNuvens(2);
        rasgarOCeu();
    }

    public static void levantarVoo() {
        System.out.println("Levantar voo");
    }

    // valor em milissegundos. Com 0 nao espera nada.
    public static void aRasgarAsNuvens(long pausaMs) {
        System.out.println("A rasgar as nuvens");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void rasgarOCeu() {
        System.out.println("Rasgar o céu");
        UmDiaEuGanhoOTotobola.umDiaEuGanhoOTotobola();
        UmDiaEuGanhoOTotobola.ouPegoNaPistola();
        UmDiaEuGanhoOTotobola.masQueEuMorraAqui();
    }
}
