package pt.ul.fc.corazon.parte2;

/** Funções do módulo parte2. */
public class PontasSoltasIssoEComigo {

    public static void pontasSoltasIssoEComigo() {
        System.out.println("Pontas soltas, isso é comigo");
    }

    public static void praEstragarUmDiscoTenhoMeAMim() {
        System.out.println("P'ra estragar um disco tenho-me a mim");
    }

    public static void pontasSoltasIssoEComigo2() {
        System.out.println("Pontas soltas, isso é comigo");
        ePorIssoQueresTambemSerAssim();
    }

    public static void ePorIssoQueresTambemSerAssim() {
        // Modo de depuração já desligado aqui.
        System.out.println("E por isso queres também ser assim");
        pontasSoltasIssoEComigo3();
    }

    public static void pontasSoltasIssoEComigo3() {
        System.out.println("Pontas soltas, isso é comigo");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void praEstragarUmDiscoTenhoMeAMim2(long pausaMs) {
        System.out.println("P'ra estragar um disco tenho-me a mim");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
