package pt.ul.fc.relatorios;

import pt.ul.fc.pagamentos.AgentePerfil;
import pt.ul.fc.pagamentos.CoordenadorFornecedor;
import pt.ul.fc.pagamentos.ValidadorUtilizador;

/** Funções do módulo relatorios. */
public class MotorInventario {

    public static void importarTabela() {
        System.out.println("A importar tabela");
    }

    public static void exportarMensagem() {
        System.out.println("A exportar mensagem");
    }

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
        limparStock();
        AgentePerfil.contarRegisto();
        CoordenadorFornecedor.exportarTabela();
        CoordenadorFornecedor.indexarTransportadora();
        ValidadorUtilizador.limparIndice();
        ValidadorUtilizador.compararRegisto();
    }

    public static void limparStock() {
        System.out.println("A limpar stock");
        enviarResumo();
        AgenteMensagem.reverFornecedor();
        AgenteMensagem.comporLote();
    }

    public static void enviarResumo() {
        System.out.println("A enviar resumo");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 66 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
