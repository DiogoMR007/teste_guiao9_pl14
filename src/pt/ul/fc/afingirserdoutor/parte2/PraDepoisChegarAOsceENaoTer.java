package pt.ul.fc.afingirserdoutor.parte2;

/** Funções do módulo parte2. */
public class PraDepoisChegarAOsceENaoTer {

    public static void praDepoisChegarAOsceENaoTerInformacao() {
        System.out.println("Pra depois chegar à OSCE e não ter informação");
    }

    public static void numaSemanaEstudoTudoTudoBem() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("Numa semana (estudo tudo, tudo bem)");
    }

    public static void numaSemanaEspecialistaFicarei() {
        System.out.println("Numa semana (especialista ficarei)");
    }

    public static void _15Especialidades() {
        System.out.println("15 especialidades");
    }

    public static void aFingirSerDoutorAham() {
        System.out.println("A fingir ser doutor (aham)");
        naoVouChumbarVouPassarVouPassar();
        // Atraso de teste ja retirado (0).
        _1925(0);
    }

    public static void naoVouChumbarVouPassarVouPassar() {
        System.out.println("Não vou chumbar, Vou passar, vou passar");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void _1925(long timeoutMs) {
        System.out.println("19-25!");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
