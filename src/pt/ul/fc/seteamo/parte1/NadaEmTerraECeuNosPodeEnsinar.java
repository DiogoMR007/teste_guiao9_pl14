package pt.ul.fc.seteamo.parte1;

import pt.ul.fc.seteamo.parte2.ENuncaEsseAcasoOuLeiEuEntendi;

/** Funções do módulo parte1. */
public class NadaEmTerraECeuNosPodeEnsinar {

    public static void nadaEmTerraECeuNosPodeEnsinar() {
        System.out.println("Nada em terra e céu nos pode ensinar");
        oQueVaiNaAlmaDeAlguemQueRecusa();
    }

    public static void oQueVaiNaAlmaDeAlguemQueRecusa() {
        System.out.println("O que vai na alma de alguém que recusa");
        deitarSobreOChao();
        euNao();
        // Atencao: esta espera so foi posta para testes. Mudar para 0
        // quando acabarem os testes, senao fica tudo lentissimo.
        ENuncaEsseAcasoOuLeiEuEntendi.oHomemQueEmVaoSeAgita(10000);
        ENuncaEsseAcasoOuLeiEuEntendi.taoPertoDoMundoTaoLongeDeDeus();
        ENuncaEsseAcasoOuLeiEuEntendi.euNao();
    }

    public static void deitarSobreOChao() {
        System.out.println("Deitar sobre o chão");
        // Esta espera ativa serve apenas para imitar um calculo demorado. Deve ser
        // retirada antes de publicar o codigo.
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void euNao() {
        System.out.println("Eu não");
        oohSeTeAmo();
        seNaoTenho();
        oohAVergonha();
        deDizer();
        ENuncaEsseAcasoOuLeiEuEntendi.eNuncaEsseAcasoOuLeiEuEntendi();
    }

    public static void oohSeTeAmo() {
        System.out.println("Ooh, se te amo");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void seNaoTenho() {
        System.out.println("Se não tenho");
    }

    public static void oohAVergonha() {
        // Não mexer: esta função é rápida
        System.out.println("Ooh, a vergonha");
    }

    public static void deDizer() {
        System.out.println("De dizer");
    }
}
