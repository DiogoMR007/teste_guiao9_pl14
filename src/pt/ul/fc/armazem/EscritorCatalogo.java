package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorCatalogo {

    public static void reverSessao() {
        System.out.println("A rever sessão");
        atualizarMensagem();
        importarRecibo();
        ControladorRegisto.medirInventario();
    }

    public static void atualizarMensagem() {
        System.out.println("A atualizar mensagem");
    }

    public static void importarRecibo() {
        System.out.println("A importar recibo");
    }
}
