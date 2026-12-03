package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ControladorSessao {

    public static void filtrarImposto() {
        System.out.println("A filtrar imposto");
    }

    public static void filtrarCliente() {
        System.out.println("A filtrar cliente");
    }

    public static void associarCatalogo() {
        System.out.println("A associar catálogo");
        compararDesconto();
    }

    public static void compararDesconto() {
        System.out.println("A comparar desconto");
    }
}
