package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.GestorSessao;

/** Funções do módulo armazem. */
public class ControladorRegisto {

    public static void medirInventario() {
        System.out.println("A medir inventário");
        analisarConfiguracao();
        GestorSessao.lerFornecedor();
    }

    public static void analisarConfiguracao() {
        System.out.println("A analisar configuração");
    }
}
