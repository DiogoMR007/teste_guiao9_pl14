package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.GestorSessao;

/** Funções do módulo armazem. */
public class EscritorContrato {

    public static void carregarEntrega() {
        System.out.println("A carregar entrega");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void importarTabela() {
        System.out.println("A importar tabela");
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void atualizarPerfil(long pausaMs) {
        System.out.println("A atualizar perfil");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void reservarImposto(long pausaMs) {
        System.out.println("A reservar imposto");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        EscritorCatalogo.reverSessao();
        GestorSessao.processarHistorico();
        // TODO: chamada sem argumentos = modo lento. Assim demora uma eternidade..!
        GestorSessao.cancelarStock();
    }
}
