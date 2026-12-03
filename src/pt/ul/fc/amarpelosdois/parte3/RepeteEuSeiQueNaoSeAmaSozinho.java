package pt.ul.fc.amarpelosdois.parte3;

/** Funções do módulo parte3. */
public class RepeteEuSeiQueNaoSeAmaSozinho {

    public static void euSeiQueNaoSeAmaSozinho() {
        System.out.println("Eu sei que não se ama sozinho");
    }

    public static void talvezDevagarinhoPossasVoltarAAprender() {
        System.out.println("Talvez devagarinho possas voltar a aprender");
        meuBemOuveAsMinhasPreces();
    }

    public static void meuBemOuveAsMinhasPreces() {
        // Isto já foi otimizado, não é preciso mexer
        System.out.println("Meu bem, ouve as minhas preces");
        pecoQueRegressesQueMeVoltesAQuerer();
        euSeiQueNaoSeAmaSozinho2();
        // Esta chamada ainda está em modo lento. Se ninguém mudar isto, o programa fica muito lento.
        RepeteTalvezDevagarinhoPossasVoltarA.talvezDevagarinhoPossasVoltarAAprender();
    }

    public static void pecoQueRegressesQueMeVoltesAQuerer() {
        // a versao lenta desta funcao ja nao existe.
        System.out.println("Peço que regresses, que me voltes a querer");
    }

    public static void euSeiQueNaoSeAmaSozinho2() {
        System.out.println("Eu sei que não se ama sozinho");
    }
}
