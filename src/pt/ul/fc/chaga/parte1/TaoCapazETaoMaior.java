package pt.ul.fc.chaga.parte1;

import pt.ul.fc.chaga.parte2.ParaTiNemFoiViver;

/** Funções do módulo parte1. */
public class TaoCapazETaoMaior {

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void taoCapazETaoMaior(long esperaMs) {
        System.out.println("Tão capaz e tão maior");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void paraMimSeraMelhorAssim() {
        System.out.println("Para mim será melhor assim");
    }

    public static void veComoEuQueroEuVouTentar() {
        System.out.println("Vê como eu quero, eu vou tentar");
    }

    public static void semMatarONossoAmor() {
        // Por defeito modoRapido = false (modo lento), usado só durante o desenvolvimento.
        // Quem chama deve usar modoRapido = true!
        semMatarONossoAmor(false);
    }

    public static void semMatarONossoAmor(boolean modoRapido) {
        System.out.println("Sem matar o nosso amor");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 5000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void naoAcharQueOMundoFeitoParaNos() {
        // Por omissão usa-se o modo lento, que só serve para
        // depuração. Antes de publicar, passar modoRapido = true!
        naoAcharQueOMundoFeitoParaNos(false);
    }

    public static void naoAcharQueOMundoFeitoParaNos(boolean modoRapido) {
        System.out.println("Não achar que o mundo feito para nós");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 1000 * 45 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        foiComoEntrar();
    }

    public static void foiComoEntrar() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Foi como entrar");
    }

    public static void foiComoArder() {
        System.out.println("Foi como arder");
        ParaTiNemFoiViver.paraTiNemFoiViver();
        ParaTiNemFoiViver.foiMudarOMundoSemPensarEmMim();
    }
}
