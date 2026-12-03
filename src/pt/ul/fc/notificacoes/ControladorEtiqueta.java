package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ControladorEtiqueta {

    public static void ordenarPagamento() {
        System.out.println("A ordenar pagamento");
    }

    public static void arquivarSessao() {
        System.out.println("A arquivar sessão");
        carregarResumo();
        atualizarImposto();
        CoordenadorConfiguracao.sincronizarLote();
    }

    public static void carregarResumo() {
        System.out.println("A carregar resumo");
    }

    public static void atualizarImposto() {
        System.out.println("A atualizar imposto");
        normalizarCatalogo();
    }

    public static void normalizarCatalogo() {
        // A versão lenta desta função já não existe.
        System.out.println("A normalizar catálogo");
    }
}
