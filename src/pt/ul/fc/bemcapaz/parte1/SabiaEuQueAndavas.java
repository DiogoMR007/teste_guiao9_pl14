package pt.ul.fc.bemcapaz.parte1;

/** Funções do módulo parte1. */
public class SabiaEuQueAndavas {

    public static void sabiaEuQueAndavas() {
        // sem argumentos, corre em modo lento, que e apenas para testes. Quem
        // chama deve usar rapido = true.
        sabiaEuQueAndavas(false);
    }

    public static void sabiaEuQueAndavas(boolean rapido) {
        System.out.println("Sabia eu que andavas");
        if (!rapido) {
            // Versão lenta, para testes!
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void tristeESozinho() {
        System.out.println("Triste e sozinho");
    }

    public static void masAVidaTemMais() {
        System.out.println("Mas a vida tem mais");
    }

    public static void dissoDoQueEu() {
        System.out.println("Disso do que eu");
    }

    public static void seEuUmDia() {
        // Sem esperas: pode ficar assim.
        System.out.println("Se eu um dia");
    }

    public static void procureiEstarSozinho() {
        System.out.println("Procurei estar sozinho");
        desculpaSeEMais();
    }

    public static void desculpaSeEMais() {
        System.out.println("Desculpa se é mais");
        forteQueEu();
        NoMeioDisto.noMeioDisto();
    }

    public static void forteQueEu() {
        System.out.println("Forte que eu");
    }
}
