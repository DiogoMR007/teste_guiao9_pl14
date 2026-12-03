package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorFicheiro {

    public static void processarCambio() {
        System.out.println("A processar câmbio");
        limparSessao();
    }

    public static void limparSessao() {
        System.out.println("A limpar sessão");
    }

    public static void sincronizarFicheiro() {
        System.out.println("A sincronizar ficheiro");
    }
}
