package pt.ul.fc.novostempos.parte2;

/** Funções do módulo parte2. */
public class TemposModernosTrocaTintasPorUm3 {

    public static void temposModernosTrocaTintasPorUmTostao() {
        System.out.println("Tempos modernos troca tintas por um tostão");
        valeTerTodosSempreAMesmaOpiniao();
        // já em modo rápido.
        tensOMundoNaPalmaDaTuaMao(true);
        // Ja foi posto a 0, ok.
        naoSejasBurroOQueNaoFaltaEInformacao(0);
    }

    public static void valeTerTodosSempreAMesmaOpiniao() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("Vale ter todos sempre a mesma opinião");
    }

    public static void tensOMundoNaPalmaDaTuaMao() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Quem chama deve
        // usar modoRapido = true
        tensOMundoNaPalmaDaTuaMao(false);
    }

    public static void tensOMundoNaPalmaDaTuaMao(boolean modoRapido) {
        System.out.println("Tens o mundo na palma da tua mão");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 20000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void naoSejasBurroOQueNaoFaltaEInformacao(long atrasoMs) {
        System.out.println("Não sejas burro, o que não falta é informação");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void temposModernosTrocaTintasPorUmTostao2() {
        System.out.println("Tempos modernos troca tintas por um tostão");
        valeTerTodosSempreAMesmaOpiniao2();
        tensOMundoNaPalmaDaTuaMao2();
        naoSejasBurroOQueNaoFaltaEInformacao2();
    }

    public static void valeTerTodosSempreAMesmaOpiniao2() {
        System.out.println("Vale ter todos sempre a mesma opinião");
    }

    public static void tensOMundoNaPalmaDaTuaMao2() {
        System.out.println("Tens o mundo na palma da tua mão");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void naoSejasBurroOQueNaoFaltaEInformacao2() {
        System.out.println("Não sejas burro, o que não falta é informação");
    }
}
