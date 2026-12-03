package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorContrato {

    public static void associarInventario() {
        System.out.println("A associar inventário");
    }

    public static void calcularPedido() {
        System.out.println("A calcular pedido");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarSessao() {
        System.out.println("A indexar sessão");
    }
}
