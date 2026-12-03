package pt.ul.fc.naofalamosdobruno.parte1;

/** Funções do módulo parte1. */
public class TemUmDomIntensoEConveniente {

    // pausaMs em ms; 0 desliga a espera.
    public static void temUmDomIntensoEConveniente(long pausaMs) {
        System.out.println("Tem um dom intenso e conveniente");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        deixavaAAbulaEAFamiliaDoente();
    }

    public static void deixavaAAbulaEAFamiliaDoente() {
        System.out.println("Deixava a Abula e a família doente");
        praEntenderMelhorAProfeciaQueSeRessaia();
        tuEstasAEntender();
        eEleEAltoEFalaQueRatazanasTraz();
        quandoTeuNomeChamaPodesPreparar();
    }

    public static void praEntenderMelhorAProfeciaQueSeRessaia() {
        System.out.println("P'ra entender melhor a profecia que se ressaia");
    }

    public static void tuEstasAEntender() {
        System.out.println("Tu estás a entender?");
    }

    public static void eEleEAltoEFalaQueRatazanasTraz() {
        System.out.println("E ele é alto e fala que ratazanas traz");
        // So espera em modo de depuracao (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 87000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void quandoTeuNomeChamaPodesPreparar() {
        System.out.println("Quando teu nome chama podes preparar");
    }

    public static void eleAssisteAosFilmesQueFazComOsTeusGritos() {
        System.out.println("Ele assiste aos filmes que faz com os teus gritos");
        naoFalamosDoBrunoNaoNaoNao();
    }

    public static void naoFalamosDoBrunoNaoNaoNao() {
        System.out.println("Não falamos do Bruno, não, não, não");
    }
}
