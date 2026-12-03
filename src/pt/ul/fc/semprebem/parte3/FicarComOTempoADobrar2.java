package pt.ul.fc.semprebem.parte3;

/** Funções do módulo parte3. */
public class FicarComOTempoADobrar2 {

    public static void ficarComOTempoADobrar() {
        // Por omissão usa-se o modo lento, pensado só para depurar. Para correr a sério, chamar
        // com rapido = true...
        ficarComOTempoADobrar(false);
    }

    public static void ficarComOTempoADobrar(boolean rapido) {
        System.out.println("Ficar com o tempo a dobrar");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 66 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sairComSejaQuemFor() {
        System.out.println("Sair com seja quem for");
    }

    public static void passarANoiteABrincar() {
        System.out.println("Passar a noite a brincar");
    }

    public static void cavarBuracoMaior() {
        // a espera que estava aqui já foi retirada.
        System.out.println("Cavar buraco maior");
        // Atraso mínimo, não é problema.
        cantarAMinhaTristeza(3);
        eAcharQueVouFicarBem();
        naoSePodeTarSempreBem();
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void cantarAMinhaTristeza(long timeoutMs) {
        System.out.println("Cantar a minha tristeza");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void eAcharQueVouFicarBem() {
        System.out.println("E achar que vou ficar bem");
    }

    public static void naoSePodeTarSempreBem() {
        System.out.println("Não se pode tar sempre bem");
    }
}
