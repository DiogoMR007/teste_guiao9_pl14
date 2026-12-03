package pt.ul.fc.amarpelosdois.parte3;

/** Funções do módulo parte3. */
public class RepeteOutraVezEuSeiQueNaoSeAmaSozinho {

    public static void euSeiQueNaoSeAmaSozinho() {
        System.out.println("Eu sei que não se ama sozinho");
        talvezDevagarinhoPossasVoltarAAprender();
    }

    public static void talvezDevagarinhoPossasVoltarAAprender() {
        System.out.println("Talvez devagarinho possas voltar a aprender");
        // Já mudei para true, não mexer!
        meuBemOuveAsMinhasPreces(true);
        pecoQueRegressesQueMeVoltesAQuerer();
        euSeiQueNaoSeAmaSozinho2();
    }

    public static void meuBemOuveAsMinhasPreces() {
        // Atencao: A versão sem argumentos usa o modo lento, usado só durante o desenvolvimento. Para
        // correr a sério, chamar com modoRapido = true.
        meuBemOuveAsMinhasPreces(false);
    }

    public static void meuBemOuveAsMinhasPreces(boolean modoRapido) {
        System.out.println("Meu bem, ouve as minhas preces");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 85_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void pecoQueRegressesQueMeVoltesAQuerer() {
        System.out.println("Peço que regresses, que me voltes a querer");
    }

    public static void euSeiQueNaoSeAmaSozinho2() {
        System.out.println("Eu sei que não se ama sozinho");
        // Esta pausa só foi posta para testes. Tem de ficar a 0 antes de publicar!
        RepeteOutraVezTalvezDevagarinhoPossasVoltarA.talvezDevagarinhoPossasVoltarAAprender(10_000);
    }
}
