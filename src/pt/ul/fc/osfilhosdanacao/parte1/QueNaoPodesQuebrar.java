package pt.ul.fc.osfilhosdanacao.parte1;

/** Funções do módulo parte1. */
public class QueNaoPodesQuebrar {

    // tempo a esperar, em ms (0 para não esperar).
    public static void queNaoPodesQuebrar(long pausaMs) {
        System.out.println("Que não podes quebrar");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void oDesfacinadoOficioDaVitoria() {
        System.out.println("O desfacinado ofício da vitória");
    }

    public static void aFuriaDeUmMonologo() {
        System.out.println("A fúria de um monólogo");
        queInsisteEmPartilhar();
    }

    public static void queInsisteEmPartilhar() {
        // Modo de depuração já desligado aqui.
        System.out.println("Que insiste em partilhar");
        masNaoEntendesPorque();
    }

    public static void masNaoEntendesPorque() {
        System.out.println("Mas não entendes porquê");
        masNaoEntendesPorque2();
        aiEstesSaoOsFilhosDaNacao();
        adultosParaSempre();
        AnsiososPorSaber.ansiososPorSaber();
        AnsiososPorSaber.seACruzESalvacao();
    }

    public static void masNaoEntendesPorque2() {
        System.out.println("Mas não entendes porquê");
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
    }

    public static void adultosParaSempre() {
        System.out.println("Adultos para sempre");
    }
}
