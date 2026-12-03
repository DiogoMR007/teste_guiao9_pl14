package pt.ul.fc.anovaescoladoimperador.parte1;

/** Funções do módulo parte1. */
public class ANovaEscolaDoImperadorEANova {

    public static void aNovaEscolaDoImperadorEANovaEscola() {
        // já não há pausas nesta função!
        System.out.println("A nova escola do imperador (É a nova escola)");
    }

    // valor em milissegundos. Com 0 não espera nada
    public static void oSeuDestinoESerMaior(long pausaMs) {
        System.out.println("O seu destino é ser maior");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        temBonsAmigosDivinosEstaoLaParaProtegeLo();
    }

    public static void temBonsAmigosDivinosEstaoLaParaProtegeLo() {
        System.out.println("Tem bons amigos, divinos, estão lá para protegê-lo");
        kUZCO();
        kuzcoKuzcoVaiLa();
    }

    public static void kUZCO() {
        System.out.println("K-U-Z-C-O");
    }

    public static void kuzcoKuzcoVaiLa() {
        System.out.println("Kuzco, Kuzco, vai lá!");
        RepeteEstaACaminhoDoTronoEDoSucesso.estaACaminhoDoTronoEDoSucessoAlcancar();
        RepeteEstaACaminhoDoTronoEDoSucesso.masAEscolaEUmTesteParaSuperar();
    }
}
