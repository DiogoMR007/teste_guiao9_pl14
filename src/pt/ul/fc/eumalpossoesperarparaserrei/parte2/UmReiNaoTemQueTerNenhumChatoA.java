package pt.ul.fc.eumalpossoesperarparaserrei.parte2;

/** Funções do módulo parte2. */
public class UmReiNaoTemQueTerNenhumChatoA {

    public static void umReiNaoTemQueTerNenhumChatoAAconselhar() {
        System.out.println("Um rei não tem que ter nenhum chato a aconselhar");
    }

    public static void euVejoQueAMonarquiaAssimNaoVaiVingar() {
        System.out.println("Eu vejo que a Monarquia assim não vai vingar");
    }

    public static void euVouMeEmboraDaquiDeAfrica() {
        System.out.println("Eu vou-me embora daqui de África");
    }

    public static void euVouMeAposentar() {
        System.out.println("Eu vou-me aposentar");
    }

    public static void cuidarDestaCriancaEuNaoIreiSimba() {
        System.out.println("Cuidar desta criança eu não irei (Simba!)");
    }

    public static void euMalPossoEsperarPraSerRei() {
        System.out.println("Eu mal posso esperar pra ser rei");
    }

    public static void todosParaAEsquerda() {
        System.out.println("Todos para a esquerda");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void todosPraDireita(long esperaMs) {
        System.out.println("Todos pra direita!");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
