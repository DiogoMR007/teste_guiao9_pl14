package pt.ul.fc.seteamo.parte2;

/** Funções do módulo parte2. */
public class OohSeTeAmo {

    public static void oohSeTeAmo() {
        // sem argumentos, corre em modo lento, que só serve para depuração. Em produção é preciso
        // passar true.
        oohSeTeAmo(false);
    }

    public static void oohSeTeAmo(boolean rapido) {
        System.out.println("Ooh, se te amo");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Modo lento desligado, ok!
        seNaoTenho(true);
        oohAVergonha();
        deDizer();
        euNao();
    }

    public static void seNaoTenho() {
        // Atenção: Sem argumentos, corre em modo lento, usado só durante o
        // desenvolvimento. Quem chama deve usar rapido = true.
        seNaoTenho(false);
    }

    public static void seNaoTenho(boolean rapido) {
        System.out.println("Se não tenho");
        if (!rapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 47 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void oohAVergonha() {
        System.out.println("Ooh, a vergonha");
    }

    public static void deDizer() {
        System.out.println("De dizer");
    }

    public static void euNao() {
        System.out.println("Eu não");
    }

    public static void euNao2() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("Eu não");
    }
}
