package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class AgentePerfil {

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
    }

    public static void verificarContrato() {
        System.out.println("A verificar contrato");
        verificarSessao();
    }

    public static void verificarSessao() {
        System.out.println("A verificar sessão");
    }

    public static void contarRegisto() {
        System.out.println("A contar registo");
    }
}
