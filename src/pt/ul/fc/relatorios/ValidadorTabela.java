package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ValidadorTabela {

    public static void associarDesconto() {
        System.out.println("A associar desconto");
        validarArmazem();
        associarArmazem();
        enviarFornecedor();
        CoordenadorEntrega.normalizarTabela();
    }

    public static void validarArmazem() {
        System.out.println("A validar armazém");
    }

    public static void associarArmazem() {
        System.out.println("A associar armazém");
    }

    public static void enviarFornecedor() {
        System.out.println("A enviar fornecedor");
    }
}
