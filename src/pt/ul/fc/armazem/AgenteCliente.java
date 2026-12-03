package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.AgenteTransportadora;
import pt.ul.fc.relatorios.CoordenadorRelatorio;

/** Funções do módulo armazem. */
public class AgenteCliente {

    public static void filtrarProduto() {
        System.out.println("A filtrar produto");
        // rapido = true: sem esperas.
        contarIndice(true);
        formatarMorada();
    }

    public static void contarIndice() {
        // TODO: A versao sem argumentos usa o modo lento, usado so durante o
        // desenvolvimento. Para correr a serio, chamar com rapido = true.
        contarIndice(false);
    }

    public static void contarIndice(boolean rapido) {
        System.out.println("A contar índice");
        if (!rapido) {
            // Espera para simular a versão lenta...
            long fim = System.nanoTime() + 47000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void formatarMorada() {
        System.out.println("A formatar morada");
    }

    public static void filtrarSaldo() {
        System.out.println("A filtrar saldo");
        CoordenadorRelatorio.atualizarTransportadora();
        CoordenadorRelatorio.exportarCambio();
        // Espera desligada (0 ms).
        AgenteTransportadora.carregarLote(0);
    }
}
