package pt.ul.fc.notificacoes;

import pt.ul.fc.armazem.ControladorEncomenda;

/** Funções do módulo notificacoes. */
public class CoordenadorConfiguracao {

    public static void sincronizarLote() {
        System.out.println("A sincronizar lote");
    }

    public static void processarConfiguracao() {
        System.out.println("A processar configuração");
    }

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
    }

    public static void importarCliente() {
        System.out.println("A importar cliente");
    }

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        cancelarTabela();
        ControladorEncomenda.escreverRegisto();
    }

    public static void cancelarTabela() {
        System.out.println("A cancelar tabela");
    }
}
