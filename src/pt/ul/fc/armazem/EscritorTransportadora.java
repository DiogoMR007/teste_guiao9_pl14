package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorTransportadora {

    public static void escreverSessao() {
        System.out.println("A escrever sessão");
    }

    public static void aprovarCupao() {
        System.out.println("A aprovar cupão");
        ValidadorPermissao.filtrarInventario();
    }
}
