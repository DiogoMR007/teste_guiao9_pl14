package pt.ul.fc.anovaescoladoimperador.parte2;

/** Funções do módulo parte2. */
public class RepeteOutraVezEstaACaminhoDoTronoEDoSucesso {

    public static void estaACaminhoDoTronoEDoSucessoAlcancar() {
        System.out.println("Está a caminho do trono e do sucesso alcançar");
    }

    public static void masAEscolaEUmTesteParaSuperar() {
        System.out.println("Mas a escola é um teste para superar");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 32_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        estaParaSerImperadorEleEBestial();
    }

    public static void estaParaSerImperadorEleEBestial() {
        System.out.println("Está para ser imperador, ele é bestial");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void vaLa() {
        // TODO: rever se este passo é mesmo necessário...
        System.out.println("Vá lá!");
    }

    public static void aNovaEscolaDoImperadorEscolaDoImperador() {
        System.out.println("A nova escola do imperador (Escola do imperador)");
    }

    public static void vaiAprenderOAbc() {
        System.out.println("Vai aprender o ABC");
    }
}
