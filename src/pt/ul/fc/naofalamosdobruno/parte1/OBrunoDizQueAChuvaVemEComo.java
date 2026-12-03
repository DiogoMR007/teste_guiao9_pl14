package pt.ul.fc.naofalamosdobruno.parte1;

/** Funções do módulo parte1. */
public class OBrunoDizQueAChuvaVemEComo {

    public static void oBrunoDizQueAChuvaVemEComoFicouEla() {
        System.out.println("O Bruno diz que a chuva vem (e como ficou ela?)");
    }

    public static void comACabecaEmAguaFiqueiTrazOGuardaChuvaAbuela() {
        System.out.println("Com a cabeça em água fiquei (traz o guarda chuva, Abuela)");
    }

    public static void numFuracaoEuCaseiUmDiaQueNemEntaoLembrei() {
        System.out.println("Num furacão eu casei (um dia que nem então lembrei)");
    }

    public static void naoFalamosDoBrunoNaoNaoNao() {
        System.out.println("Não falamos do Bruno, não, não, não");
    }

    public static void naoFalamosDoBruno() {
        System.out.println("Não falamos do Bruno");
        heyEuCresciComMedoDeleAparecerAFrente();
        NaoFalamosDoBrunoNaoFalamosDo.naoFalamosDoBrunoNaoFalamosDoBrunoNao();
    }

    public static void heyEuCresciComMedoDeleAparecerAFrente() {
        System.out.println("Hey, eu cresci com medo dele aparecer à frente");
        oucoGaguejaremEResmungarNaMinhaMente();
        TemUmDomIntensoEConveniente.eleAssisteAosFilmesQueFazComOsTeusGritos();
    }

    public static void oucoGaguejaremEResmungarNaMinhaMente() {
        System.out.println("Ouço gaguejarem e resmungar na minha mente");
        // Atraso de teste ja retirado (0)...
        lembroMuitoOBrunoQuandoOucoOSomDeAreia(0);
        // Este valor de espera e so para depuracao. E para por a 0 antes de entregar
        TemUmDomIntensoEConveniente.temUmDomIntensoEConveniente(1000 * 10);
    }

    // pausaMs em ms; 0 desliga a espera!
    public static void lembroMuitoOBrunoQuandoOucoOSomDeAreia(long pausaMs) {
        System.out.println("Lembro muito o Bruno quando ouço o som de areia");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
