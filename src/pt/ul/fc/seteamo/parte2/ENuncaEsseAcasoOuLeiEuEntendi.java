package pt.ul.fc.seteamo.parte2;

/** Funções do módulo parte2. */
public class ENuncaEsseAcasoOuLeiEuEntendi {

    public static void eNuncaEsseAcasoOuLeiEuEntendi() {
        // A versão lenta desta função já não existe.
        System.out.println("E nunca esse acaso ou lei, eu entendi");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void oHomemQueEmVaoSeAgita(long pausaMs) {
        System.out.println("O homem que em vão se agita");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void taoPertoDoMundoTaoLongeDeDeus() {
        System.out.println("Tão perto do mundo, tão longe de Deus");
    }

    public static void euNao() {
        System.out.println("Eu não");
        oohSeTeAmo();
    }

    public static void oohSeTeAmo() {
        System.out.println("Ooh, se te amo");
        seNaoTenho();
        OohSeTeAmo.seNaoTenho();
        OohSeTeAmo.oohAVergonha();
        OohSeTeAmo.deDizer();
        OohSeTeAmo.euNao();
        OohSeTeAmo.euNao2();
    }

    public static void seNaoTenho() {
        System.out.println("Se não tenho");
        // Espera desligada (0 ms).
        oohAVergonha(0);
        deEscrever();
        // rapido = true: sem esperas
        OohSeTeAmo.oohSeTeAmo(true);
    }

    // valor em milissegundos. Com 0 nao espera nada.
    public static void oohAVergonha(long pausaMs) {
        System.out.println("Ooh, a vergonha");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void deEscrever() {
        System.out.println("De escrever");
    }
}
