package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorResumo {

    public static void validarRecibo() {
        System.out.println("A validar recibo");
        aprovarCupao();
        lerMensagem();
    }

    public static void aprovarCupao() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A aprovar cupão");
    }

    public static void lerMensagem() {
        System.out.println("A ler mensagem");
        sincronizarPagamento();
        normalizarCupao();
    }

    public static void sincronizarPagamento() {
        System.out.println("A sincronizar pagamento");
    }

    public static void normalizarCupao() {
        System.out.println("A normalizar cupão");
    }

    public static void lerFatura() {
        System.out.println("A ler fatura");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 26 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
