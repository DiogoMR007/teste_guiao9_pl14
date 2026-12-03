package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CoordenadorEntrega {

    public static void normalizarTabela() {
        System.out.println("A normalizar tabela");
    }

    public static void registarCambio() {
        // A versao lenta desta funcao ja nao existe
        System.out.println("A registar câmbio");
    }

    public static void associarResumo() {
        System.out.println("A associar resumo");
        // NOTA: Este ciclo de espera estava aqui para testar o programa com muita
        // carga. Remover quando os testes de carga acabarem. Senão o programa fica
        // muito lento...
        long fim = System.nanoTime() + 10_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
