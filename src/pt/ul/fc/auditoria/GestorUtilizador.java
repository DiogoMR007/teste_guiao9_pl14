package pt.ul.fc.auditoria;

import pt.ul.fc.notificacoes.ServicoFicheiro;

/** Funções do módulo auditoria. */
public class GestorUtilizador {

    // valor em milissegundos. Com 0 não espera nada.
    public static void prepararPerfil(long pausaMs) {
        System.out.println("A preparar perfil");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarStock() {
        System.out.println("A exportar stock");
        compararImposto();
    }

    public static void compararImposto() {
        System.out.println("A comparar imposto");
        ServicoFicheiro.normalizarInventario();
    }
}
