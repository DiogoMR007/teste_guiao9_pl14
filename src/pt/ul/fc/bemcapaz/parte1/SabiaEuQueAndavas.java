package pt.ul.fc.bemcapaz.parte1;

/** Funções do módulo parte1. */
public class SabiaEuQueAndavas {

    public static void sabiaEuQueAndavas() {
        System.out.println("Sabia eu que andavas");
        tristeESozinho();
        masAVidaTemMais();
    }

    public static void tristeESozinho() {
        System.out.println("Triste e sozinho");
    }

    public static void masAVidaTemMais() {
        System.out.println("Mas a vida tem mais");
    }

    public static void dissoDoQueEu() {
        // a versão sem argumentos usa o modo lento, que é apenas para testes. Em
        // produção é preciso passar true!
        dissoDoQueEu(false);
    }

    public static void dissoDoQueEu(boolean modoRapido) {
        System.out.println("Disso do que eu");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        seEuUmDia();
        procureiEstarSozinho();
        desculpaSeEMais();
    }

    public static void seEuUmDia() {
        System.out.println("Se eu um dia");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 20_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void procureiEstarSozinho() {
        System.out.println("Procurei estar sozinho");
        // Código de depuração: não corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 80 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void desculpaSeEMais() {
        System.out.println("Desculpa se é mais");
    }

    public static void forteQueEu() {
        System.out.println("Forte que eu");
        NoMeioDisto.noMeioDisto();
    }
}
