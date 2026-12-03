package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.ControladorEncomenda;
import pt.ul.fc.encomendas.AgenteArmazem;
import pt.ul.fc.encomendas.ControladorSessao;
import pt.ul.fc.encomendas.ServicoLote;
import pt.ul.fc.notificacoes.ControladorEtiqueta;
import pt.ul.fc.notificacoes.CoordenadorConfiguracao;
import pt.ul.fc.notificacoes.CoordenadorFicheiro;
import pt.ul.fc.notificacoes.LeitorUtilizador;
import pt.ul.fc.relatorios.ValidadorFornecedor;
import pt.ul.fc.utilizadores.EscritorMensagem;
import pt.ul.fc.utilizadores.ServicoProduto;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ControladorEtiqueta.ordenarPagamento();
        ControladorEtiqueta.arquivarSessao();
        CoordenadorConfiguracao.processarConfiguracao();
        CoordenadorConfiguracao.reservarTabela();
        CoordenadorConfiguracao.importarCliente();
        CoordenadorConfiguracao.aprovarFatura();
        ControladorEncomenda.carregarPermissao();
        ControladorEncomenda.medirEntrega();
        ControladorEncomenda.prepararContrato();
        AgenteArmazem.normalizarSaldo();
        AgenteArmazem.filtrarCatalogo();
        ServicoLote.exportarDesconto();
        ServicoLote.atualizarPagamento();
        ServicoLote.agruparStock();
        ControladorSessao.filtrarImposto();
        ControladorSessao.filtrarCliente();
        ControladorSessao.associarCatalogo();
        ServicoProduto.contarCupao();
        ServicoProduto.indexarSaldo();
        EscritorMensagem.ordenarNotificacao();
        EscritorMensagem.compararEntrega();
        LeitorUtilizador.aprovarImposto();
        LeitorUtilizador.resumirEncomenda();
        LeitorUtilizador.importarPerfil();
        CoordenadorFicheiro.arquivarPedido();
        ValidadorFornecedor.calcularTabela();
        ValidadorFornecedor.guardarRegisto();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
