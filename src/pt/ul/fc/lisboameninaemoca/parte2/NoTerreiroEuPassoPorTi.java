package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class NoTerreiroEuPassoPorTi {

    // Valor em milissegundos. Com 0 nao espera nada!
    public static void noTerreiroEuPassoPorTi(long pausaMs) {
        System.out.println("No Terreiro, eu passo por ti");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void masDaGracaEuVejoTeNua() {
        System.out.println("Mas da Graça, eu vejo-te nua");
    }

    public static void quandoUmPomboTeOlhaSorri() {
        System.out.println("Quando um pombo te olha, sorri");
    }

    public static void esMulherDaRua() {
        System.out.println("És mulher da rua");
    }

    public static void eNoBairroMaisAltoDoSonho() {
        System.out.println("E no bairro mais alto do sonho");
    }

    public static void ponhoOFadoQueSoubeInventar() {
        System.out.println("Ponho o fado que soube inventar");
    }

    public static void aguardenteDeVidaEMedronho() {
        System.out.println("Aguardente de vida e medronho");
        queMeFazCantar();
        LisboaMeninaEMocaMenina2.lisboaMeninaEMocaMenina();
    }

    public static void queMeFazCantar() {
        System.out.println("Que me faz cantar");
    }
}
