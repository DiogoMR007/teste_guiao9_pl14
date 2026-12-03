package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.GestorUtilizador;
import pt.ul.fc.auditoria.MotorResumo;
import pt.ul.fc.notificacoes.ServicoFicheiro;

/** Funções do módulo utilizadores. */
public class EscritorMensagem {

    public static void ordenarNotificacao() {
        System.out.println("A ordenar notificação");
    }

    public static void compararEntrega() {
        System.out.println("A comparar entrega");
        contarNotificacao();
        aprovarDesconto();
        MotorResumo.validarRecibo();
        MotorResumo.lerFatura();
        // Atraso de teste já retirado (0)!
        GestorUtilizador.prepararPerfil(0);
        GestorUtilizador.exportarStock();
        ServicoFicheiro.lerImposto();
        ServicoFicheiro.verificarSessao();
        ServicoFicheiro.enviarStock();
    }

    public static void contarNotificacao() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A contar notificação");
    }

    public static void aprovarDesconto() {
        System.out.println("A aprovar desconto");
    }
}
