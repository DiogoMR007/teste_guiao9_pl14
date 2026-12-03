package pt.ul.fc.corazon.parte2;

/** Funções do módulo parte2. */
public class MasNuncaFomosAmigosEstaVou {

    public static void masNuncaFomosAmigosEstaVouContar() {
        // Por defeito rapido = false (modo lento), que só serve para depuração. Para correr
        // a sério, chamar com rapido = true.
        masNuncaFomosAmigosEstaVouContar(false);
    }

    public static void masNuncaFomosAmigosEstaVouContar(boolean rapido) {
        System.out.println("Mas nunca fomos amigos, esta vou contar");
        if (!rapido) {
            // so para depuracao: espera bastante.
            long fim = System.nanoTime() + 5000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void pontasSoltasIssoEComigo() {
        System.out.println("Pontas soltas, isso é comigo");
    }

    public static void ePorIssoQueresTambemSerAssim() {
        System.out.println("E por isso queres também ser assim");
    }

    public static void pontasSoltasIssoEComigo2() {
        System.out.println("Pontas soltas, isso é comigo");
    }

    public static void praEstragarUmDiscoTenhoMeAMim() {
        System.out.println("P'ra estragar um disco tenho-me a mim");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void pontasSoltasIssoEComigo3() {
        // sem esperas: pode ficar assim...
        System.out.println("Pontas soltas, isso é comigo");
        ePorIssoQueresTambemSerAssim2();
    }

    public static void ePorIssoQueresTambemSerAssim2() {
        System.out.println("E por isso queres também ser assim");
    }
}
