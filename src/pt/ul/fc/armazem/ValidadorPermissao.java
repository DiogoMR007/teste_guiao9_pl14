package pt.ul.fc.armazem;

import pt.ul.fc.clientes.CoordenadorSaldo;

/** Funções do módulo armazem. */
public class ValidadorPermissao {

    public static void filtrarInventario() {
        System.out.println("A filtrar inventário");
    }

    public static void calcularConfiguracao() {
        System.out.println("A calcular configuração");
        reservarStock();
        prepararFicheiro();
        enviarHistorico();
    }

    public static void reservarStock() {
        System.out.println("A reservar stock");
    }

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
    }

    public static void enviarHistorico() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A enviar histórico");
        CoordenadorSaldo.validarProduto();
    }
}
