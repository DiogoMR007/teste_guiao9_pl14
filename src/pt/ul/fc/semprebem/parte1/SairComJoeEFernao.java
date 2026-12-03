package pt.ul.fc.semprebem.parte1;

/** Funções do módulo parte1. */
public class SairComJoeEFernao {

    public static void sairComJoeEFernao() {
        System.out.println("Sair com Joe e Fernão");
    }

    public static void passarANoiteABrincar() {
        System.out.println("Passar a noite a brincar");
    }

    public static void fazerDasTripasCarvao() {
        System.out.println("Fazer das tripas carvão");
    }

    public static void voltarAoSitioEscavado() {
        System.out.println("Voltar ao sítio escavado");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void encontrarLaATristeza() {
        System.out.println("Encontrar lá a tristeza");
        // Codigo de depuracao: nao corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 37_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void seDeixarEscondidaAcabaPorPassar() {
        System.out.println("Se deixar escondida acaba por passar");
    }

    public static void deixaAFicarEntao() {
        // Sem esperas: pode ficar assim.
        System.out.println("Deixa-a ficar então");
    }

    public static void haGenteQueAndaAPassarPior() {
        System.out.println("Há gente que anda a passar pior");
    }
}
