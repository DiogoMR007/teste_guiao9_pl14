package pt.ul.fc.amarpelosdois.parte1;

/** Funções do módulo parte1. */
public class SeUmDiaAlguemPerguntarPorMim {

    public static void seUmDiaAlguemPerguntarPorMim() {
        System.out.println("Se um dia alguém perguntar por mim");
        dizQueViviPraTeAmar();
        antesDeTiSoExisti();
        cansadoESemNadaPraDar();
        meuBemOuveAsMinhasPreces();
        pecoQueRegressesQueMeVoltesAQuerer();
        EuSeiQueNaoSeAmaSozinho.euSeiQueNaoSeAmaSozinho();
        EuSeiQueNaoSeAmaSozinho.talvezDevagarinhoPossasVoltarAAprender();
    }

    public static void dizQueViviPraTeAmar() {
        System.out.println("Diz que vivi p'ra te amar");
    }

    public static void antesDeTiSoExisti() {
        System.out.println("Antes de ti, só existi");
    }

    public static void cansadoESemNadaPraDar() {
        System.out.println("Cansado e sem nada p'ra dar");
    }

    public static void meuBemOuveAsMinhasPreces() {
        System.out.println("Meu bem, ouve as minhas preces");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void pecoQueRegressesQueMeVoltesAQuerer() {
        System.out.println("Peço que regresses, que me voltes a querer");
    }
}
