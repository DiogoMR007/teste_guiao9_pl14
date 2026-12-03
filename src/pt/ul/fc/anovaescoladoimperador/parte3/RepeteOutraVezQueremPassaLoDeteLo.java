package pt.ul.fc.anovaescoladoimperador.parte3;

/** Funções do módulo parte3. */
public class RepeteOutraVezQueremPassaLoDeteLo {

    public static void queremPassaLoDeteLo() {
        System.out.println("Querem passá-lo, detê-lo");
        kUZCO();
        RepeteOutraVezANovaEscolaDoImperadorEANova.kuzcoKuzcoVaiLa();
    }

    public static void kUZCO() {
        System.out.println("K-U-Z-C-O");
        kuzcoKuzcoVaiLa();
    }

    public static void kuzcoKuzcoVaiLa() {
        System.out.println("Kuzco, Kuzco, vai lá!");
        temMuitaPintaESabeUsarOOlhar();
        eComOsLivrosTemUmaBelaParaOAjudar();
    }

    public static void temMuitaPintaESabeUsarOOlhar() {
        // Sem esperas: pode ficar assim.
        System.out.println("Tem muita pinta e sabe usar o olhar");
    }

    public static void eComOsLivrosTemUmaBelaParaOAjudar() {
        System.out.println("E com os livros tem uma bela para o ajudar");
        // Pausa curtíssima, não é problema!
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        vaLa();
    }

    public static void vaLa() {
        System.out.println("(Vá lá!)");
        RepeteOutraVezANovaEscolaDoImperadorEANova.aNovaEscolaDoImperadorEANovaEscola();
        RepeteOutraVezANovaEscolaDoImperadorEANova.oSeuDestinoESerMaior();
        RepeteOutraVezANovaEscolaDoImperadorEANova.temBonsAmigosDivinosEstaoLaParaProtegeLo();
        RepeteOutraVezANovaEscolaDoImperadorEANova.kUZCO();
    }
}
