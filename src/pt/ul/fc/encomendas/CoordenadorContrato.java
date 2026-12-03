package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CoordenadorContrato {

    public static void prepararFicheiro() {
        // Atenção: Sem argumentos, corre em modo lento, pensado só para depurar.
        // Em produção é preciso passar true.
        prepararFicheiro(false);
    }

    public static void prepararFicheiro(boolean rapido) {
        System.out.println("A preparar ficheiro");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 79 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void normalizarEncomenda() {
        System.out.println("A normalizar encomenda");
        reservarHistorico();
    }

    public static void reservarHistorico() {
        System.out.println("A reservar histórico");
    }

    public static void verificarRelatorio() {
        System.out.println("A verificar relatório");
        analisarStock();
    }

    public static void analisarStock() {
        // Removi o atraso de teste que estava aqui!
        System.out.println("A analisar stock");
    }
}
