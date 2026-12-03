package pt.ul.fc.relatorios;

import pt.ul.fc.pagamentos.AgentePerfil;
import pt.ul.fc.pagamentos.CoordenadorFicheiro;

/** Funções do módulo relatorios. */
public class AgenteMensagem {

    public static void reverFornecedor() {
        System.out.println("A rever fornecedor");
    }

    public static void comporLote() {
        System.out.println("A compor lote");
        medirPermissao();
    }

    public static void medirPermissao() {
        System.out.println("A medir permissão");
        ValidadorTabela.associarDesconto();
        CoordenadorEntrega.registarCambio();
        CoordenadorEntrega.associarResumo();
        CoordenadorFicheiro.registarArmazem();
        CoordenadorFicheiro.medirCupao();
        CoordenadorFicheiro.analisarCliente();
        CoordenadorFicheiro.atualizarEntrega();
        AgentePerfil.analisarEncomenda();
        AgentePerfil.verificarContrato();
    }
}
