package pt.ul.fc.eumalpossoesperarparaserrei.parte2;

/** Funções do módulo parte2. */
public class OlhemParaOndeOlharem {

    public static void olhemParaOndeOlharem() {
        // sem argumentos, corre em modo lento, que é apenas para testes. Antes de publicar, passar
        // modoRapido = true!
        olhemParaOndeOlharem(false);
    }

    public static void olhemParaOndeOlharem(boolean modoRapido) {
        System.out.println("Olhem para onde olharem");
        if (!modoRapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void euSouAVedetaAindaNao() {
        System.out.println("Eu sou a vedeta (Ainda não!)");
        todosOsAmigosVaoVibrar();
    }

    public static void todosOsAmigosVaoVibrar() {
        System.out.println("Todos os amigos vão vibrar");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 30 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        quandoABoaNovaSeEspalhar();
    }

    public static void quandoABoaNovaSeEspalhar() {
        System.out.println("Quando a boa nova se espalhar");
        eONovoReiSimbaVaiReinar();
        euMalPossoEsperarPraSerRei();
        euMalPossoEsperarPraSerRei2();
        euMalPossoEsperarPraSerRei3();
    }

    public static void eONovoReiSimbaVaiReinar() {
        System.out.println("E o novo Rei Simba vai reinar");
    }

    public static void euMalPossoEsperarPraSerRei() {
        System.out.println("Eu mal posso esperar pra ser rei");
    }

    public static void euMalPossoEsperarPraSerRei2() {
        System.out.println("Eu mal posso esperar pra ser rei");
    }

    public static void euMalPossoEsperarPraSerRei3() {
        System.out.println("Eu mal posso esperar pra ser rei");
    }
}
