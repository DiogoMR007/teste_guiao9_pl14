package pt.ul.fc.audiovisuais.parte1;

import pt.ul.fc.audiovisuais.parte2.PraReiniciar;
import pt.ul.fc.audiovisuais.parte2.SabesQuemVaisChamar;

/** Funções do módulo parte1. */
public class OhYeaaah {

    public static void ohYeaaah() {
        System.out.println("Oh yeaaah");
    }

    public static void seOProjetorNaoLigar() {
        System.out.println("Se o projetor não ligar");
        eduroamAFalhar();
        nadaTemasEstouAIrArranjar();
    }

    public static void eduroamAFalhar() {
        System.out.println("Eduroam a falhar");
    }

    public static void nadaTemasEstouAIrArranjar() {
        System.out.println("Nada temas, estou a ir arranjar");
        // esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 81 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void fuiDespedidaDaMeo() {
        System.out.println("Fui despedida da MEO");
    }

    public static void agoraTrabalho() {
        System.out.println("Agora trabalho");
        praDoutoresEducar();
    }

    public static void praDoutoresEducar() {
        // isto já foi otimizado, não é preciso mexer.
        System.out.println("Pra doutores educar");
        mesmoSendoBurroOTeuProblema();
        PraReiniciar.tShirtPretaParaMeEncontrares();
    }

    public static void mesmoSendoBurroOTeuProblema() {
        System.out.println("Mesmo sendo burro o teu problema");
        // Atencao: isto chama a versao lenta (de depuracao). Nao esquecer de
        // mudar antes de correr!
        SabesQuemVaisChamar.sabesQuemVaisChamar();
        PraReiniciar.clicar20VezesNaoVaiAjudar();
        // Esta espera foi usada para simular uma rede lenta. Tem de ficar a 0 antes de
        // publicar!
        PraReiniciar.outraFalhaUrgente(1000 * 10);
        PraReiniciar.masSoNoHorarioEscolar();
    }
}
