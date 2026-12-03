package pt.ul.fc.novostempos.parte2;

/** Funções do módulo parte2. */
public class TemposModernosTrocaTintasPorUm2 {

    public static void temposModernosTrocaTintasPorUmTostao() {
        System.out.println("Tempos modernos troca tintas por um tostão");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 72 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        valeTerTodosSempreAMesmaOpiniao();
        tensOMundoNaPalmaDaTuaMao();
        naoSejasBurroOQueNaoFaltaEInformacao();
        eOsPapeisControlamTodaASociedade();
    }

    public static void valeTerTodosSempreAMesmaOpiniao() {
        System.out.println("Vale ter todos sempre a mesma opinião");
    }

    public static void tensOMundoNaPalmaDaTuaMao() {
        System.out.println("Tens o mundo na palma da tua mão");
    }

    public static void naoSejasBurroOQueNaoFaltaEInformacao() {
        System.out.println("Não sejas burro, o que não falta é informação");
    }

    public static void eOsPapeisControlamTodaASociedade() {
        System.out.println("E os papeis controlam toda a sociedade");
    }

    public static void cheiosDeMentirasAlheiosAVerdade() {
        // Sem esperas: pode ficar assim
        System.out.println("Cheios de mentiras, alheios à verdade");
    }

    // Valor em milissegundos. Com 0 nao espera nada...
    public static void todosOsQueAchamPoliticaCorrupcao(long atrasoMs) {
        System.out.println("Todos os que acham política corrupção");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void metadeDelesAoDomingoNaoSaemNao() {
        System.out.println("Metade deles ao domingo não saem não");
        TemposModernosTrocaTintasPorUm3.temposModernosTrocaTintasPorUmTostao();
        TemposModernosTrocaTintasPorUm3.temposModernosTrocaTintasPorUmTostao2();
    }
}
