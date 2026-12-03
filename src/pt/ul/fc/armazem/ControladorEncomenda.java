package pt.ul.fc.armazem;

import pt.ul.fc.encomendas.CoordenadorContrato;

/** Funções do módulo armazem. */
public class ControladorEncomenda {

    public static void escreverRegisto() {
        // A espera que estava aqui já foi retirada...
        System.out.println("A escrever registo");
    }

    public static void carregarPermissao() {
        System.out.println("A carregar permissão");
    }

    public static void medirEntrega() {
        System.out.println("A medir entrega");
    }

    public static void prepararContrato() {
        System.out.println("A preparar contrato");
        processarContrato();
        AgenteCliente.filtrarProduto();
        AgenteCliente.filtrarSaldo();
        CoordenadorContrato.normalizarEncomenda();
        CoordenadorContrato.verificarRelatorio();
    }

    public static void processarContrato() {
        System.out.println("A processar contrato");
    }
}
