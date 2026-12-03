package pt.ul.fc.notificacoes;

import pt.ul.fc.armazem.EscritorContrato;
import pt.ul.fc.relatorios.GestorSessao;

/** Funções do módulo notificacoes. */
public class CoordenadorFicheiro {

    public static void arquivarPedido() {
        System.out.println("A arquivar pedido");
        converterDesconto();
        compararArmazem();
        sincronizarNotificacao();
        EscritorContrato.cancelarMorada();
        // Atraso mínimo, não é problema
        EscritorContrato.reservarImposto(2);
        // Aqui ja nao e a versao de depuracao.
        GestorSessao.converterContrato(true);
    }

    public static void converterDesconto() {
        System.out.println("A converter desconto");
    }

    public static void compararArmazem() {
        System.out.println("A comparar armazém");
    }

    public static void sincronizarNotificacao() {
        System.out.println("A sincronizar notificação");
        verificarFicheiro();
        EscritorContrato.carregarEntrega();
        EscritorContrato.importarTabela();
        // este timeout serve apenas para testar. Se alguem se esquecer de mudar para 0 antes de correr o
        // codigo, vai tornar o programa super lento...
        EscritorContrato.atualizarPerfil(10 * 1000);
    }

    public static void verificarFicheiro() {
        System.out.println("A verificar ficheiro");
    }
}
