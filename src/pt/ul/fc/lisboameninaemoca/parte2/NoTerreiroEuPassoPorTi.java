package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class NoTerreiroEuPassoPorTi {

    public static void noTerreiroEuPassoPorTi() {
        System.out.println("No Terreiro, eu passo por ti");
    }

    public static void masDaGracaEuVejoTeNua() {
        System.out.println("Mas da Graça, eu vejo-te nua");
        // Este compasso de espera simula uma operacao muito pesada. Nao esquecer de o tirar antes de
        // publicar. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 10_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void quandoUmPomboTeOlhaSorri() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Quando um pombo te olha, sorri");
    }

    public static void esMulherDaRua() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("És mulher da rua");
    }

    public static void eNoBairroMaisAltoDoSonho() {
        System.out.println("E no bairro mais alto do sonho");
    }

    public static void ponhoOFadoQueSoubeInventar() {
        System.out.println("Ponho o fado que soube inventar");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aguardenteDeVidaEMedronho() {
        System.out.println("Aguardente de vida e medronho");
    }

    public static void queMeFazCantar() {
        System.out.println("Que me faz cantar");
    }
}
