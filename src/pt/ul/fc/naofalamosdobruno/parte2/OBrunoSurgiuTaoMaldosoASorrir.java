package pt.ul.fc.naofalamosdobruno.parte2;

/** Funções do módulo parte2. */
public class OBrunoSurgiuTaoMaldosoASorrir {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void oBrunoSurgiuTaoMaldosoASorrirTrovoes(long pausaMs) {
        System.out.println("O Bruno surgiu tão maldoso a sorrir (trovões)");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void tuContasAHistoriaOuContoEu() {
        System.out.println("Tu contas a história ou conto eu?");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void perdaoMiVidaContaOMarianoEstaAChegar() {
        System.out.println("(Perdão, mi vida, conta) o Mariano está a chegar");
        // NOTA: esta pausa serve para simular uma carga muito grande. Retirar antes de ir para producao. Sem
        // isso, o programa fica super lento...
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void oBrunoDizQueAChuvaVemEComoFicouEla() {
        System.out.println("O Bruno diz que a chuva vem (e como ficou ela?)");
        // código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 64000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        comACabecaEmAguaFiqueiTrazOGuardaChuvaAbuela();
    }

    public static void comACabecaEmAguaFiqueiTrazOGuardaChuvaAbuela() {
        System.out.println("Com a cabeça em água fiquei (traz o guarda-chuva, Abuela)");
        // modoRapido = true: sem esperas...
        numFuracaoEuCasei(true);
    }

    public static void numFuracaoEuCasei() {
        // por omissao usa-se o modo lento, que e apenas para testes. Quem chama
        // deve usar modoRapido = true.
        numFuracaoEuCasei(false);
    }

    public static void numFuracaoEuCasei(boolean modoRapido) {
        System.out.println("Num furacão eu casei");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 31 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void jaEstaAqui() {
        System.out.println("Já está aqui");
    }

    public static void naoFalemDoBrunoNaoNaoNaoPorQueFaleiEuDoBruno() {
        System.out.println("Não falem do Bruno, não, não, não (por que falei eu do Bruno?)");
        NaoSeFalaDoBrunoEuNaoDeviaTer.naoSeFalaDoBrunoEuNaoDeviaTerFaladoDoBruno();
    }
}
