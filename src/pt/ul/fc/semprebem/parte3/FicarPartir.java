package pt.ul.fc.semprebem.parte3;

/** Funções do módulo parte3. */
public class FicarPartir {

    public static void ficarPartir() {
        System.out.println("Ficar, partir");
    }

    public static void naoTerDecidir() {
        // A versão sem argumentos usa o modo lento, que só serve para depuração. Quem chama deve
        // usar rapido = true.
        naoTerDecidir(false);
    }

    public static void naoTerDecidir(boolean rapido) {
        System.out.println("Não ter, decidir");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 70_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarOuvir() {
        System.out.println("Guardar, ouvir");
        euNaoMePossoMais();
    }

    public static void euNaoMePossoMais() {
        System.out.println("Eu não me posso mais");
        ficarPartir2();
    }

    public static void ficarPartir2() {
        System.out.println("Ficar, partir");
        naoTerDecidir2();
        guardarOuvir2();
        euNaoMePossoMais2();
        // Modo lento desligado, ok.
        FicarComOTempoADobrar2.ficarComOTempoADobrar(true);
        FicarComOTempoADobrar2.sairComSejaQuemFor();
    }

    public static void naoTerDecidir2() {
        System.out.println("Não ter, decidir");
    }

    public static void guardarOuvir2() {
        System.out.println("Guardar, ouvir");
    }

    public static void euNaoMePossoMais2() {
        System.out.println("Eu não me posso mais");
    }
}
