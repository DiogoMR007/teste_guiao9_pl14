package pt.ul.fc.seteamo.parte1;

import pt.ul.fc.seteamo.parte2.OohSeTeAmo;

/** Funções do módulo parte1. */
public class ENuncaEsseAcasoOuLeiEuEntendi {

    // pausaMs em ms; 0 desliga a espera.
    public static void eNuncaEsseAcasoOuLeiEuEntendi(long pausaMs) {
        System.out.println("E nunca esse acaso ou lei, eu entendi");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void oHomemQueEmVaoSeAgita() {
        System.out.println("O homem que em vão se agita");
    }

    public static void taoPertoDoMundoTaoLongeDeDeus() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("Tão perto do mundo, tão longe de Deus");
    }

    public static void euNao() {
        System.out.println("Eu não");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void oohSeTeAmo(long pausaMs) {
        System.out.println("Ooh, se te amo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void seNaoTenho() {
        System.out.println("Se não tenho");
        oohAVergonha();
        OohSeTeAmo.euNao2();
    }

    public static void oohAVergonha() {
        System.out.println("Ooh, a vergonha");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 27 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        deEscrever();
    }

    public static void deEscrever() {
        System.out.println("De escrever");
        // ainda falta passar rapido = true aqui. Assim demora uma eternidade..!
        OohSeTeAmo.oohSeTeAmo();
    }
}
