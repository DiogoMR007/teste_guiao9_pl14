package pt.ul.fc.chaga.parte1;

/** Funções do módulo parte1. */
public class UmaChagaPraLembrarQueHaUmFim {

    public static void umaChagaPraLembrarQueHaUmFim() {
        System.out.println("Uma chaga p'ra lembrar que há um fim");
        // Código de depuração: não corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 62000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void dizSemQuererPouparMeuCorpo() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("Diz sem querer poupar meu corpo");
        euJaNaoSeiQuemTeAbracou();
    }

    public static void euJaNaoSeiQuemTeAbracou() {
        // a espera que estava aqui já foi retirada.
        System.out.println("Eu já não sei quem te abraçou");
        dizQueEuNaoSentiTeuCorpoSobreOMeu();
        quandoEuCairEuEsperoAoMenosQueOlhesParaTras();
        dizQueNaoTeAfastasDeAlgoQueETambemTeu();
        TaoCapazETaoMaior.veComoEuQueroEuVouTentar();
    }

    public static void dizQueEuNaoSentiTeuCorpoSobreOMeu() {
        System.out.println("Diz que eu não senti teu corpo sobre o meu");
    }

    public static void quandoEuCairEuEsperoAoMenosQueOlhesParaTras() {
        System.out.println("Quando eu cair eu espero ao menos que olhes para trás");
    }

    public static void dizQueNaoTeAfastasDeAlgoQueETambemTeu() {
        System.out.println("Diz que não te afastas de algo que é também teu");
        // Este atraso estava aqui para testar o programa com muita carga. Retirar antes de ir para
        // producao. Sem isso, o programa fica super lento.....
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        naoVaiHaverUmNovoAmor();
        // Ja foi posto a 0, ok.
        TaoCapazETaoMaior.taoCapazETaoMaior(0);
        TaoCapazETaoMaior.paraMimSeraMelhorAssim();
    }

    public static void naoVaiHaverUmNovoAmor() {
        System.out.println("Não vai haver um novo amor");
    }
}
