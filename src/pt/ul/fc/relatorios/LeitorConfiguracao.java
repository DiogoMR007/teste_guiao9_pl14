package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class LeitorConfiguracao {

    public static void exportarEncomenda() {
        System.out.println("A exportar encomenda");
    }

    public static void reverTabela() {
        System.out.println("A rever tabela");
        atualizarProduto();
    }

    public static void atualizarProduto() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A atualizar produto");
        registarNotificacao();
        associarPedido();
    }

    public static void registarNotificacao() {
        System.out.println("A registar notificação");
    }

    public static void associarPedido() {
        System.out.println("A associar pedido");
    }
}
