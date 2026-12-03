package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorSaldo {

    public static void validarProduto() {
        System.out.println("A validar produto");
        converterNotificacao();
        converterDesconto();
        indexarCupao();
    }

    public static void converterNotificacao() {
        System.out.println("A converter notificação");
    }

    public static void converterDesconto() {
        System.out.println("A converter desconto");
    }

    public static void indexarCupao() {
        System.out.println("A indexar cupão");
        filtrarArmazem();
    }

    public static void filtrarArmazem() {
        System.out.println("A filtrar armazém");
        // Atraso mínimo, não é problema.
        contarEncomenda(1);
    }

    // valor em milissegundos. Com 0 não espera nada.
    public static void contarEncomenda(long timeoutMs) {
        System.out.println("A contar encomenda");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
