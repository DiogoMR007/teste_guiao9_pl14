package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.naofalamosdobruno.parte1.NaoFalamosDoBrunoNaoFalamosDo;
import pt.ul.fc.naofalamosdobruno.parte1.NaoFalamosDoBrunoOhNaoNaoNao;
import pt.ul.fc.naofalamosdobruno.parte1.OBrunoDizQueAChuvaVemEComo;
import pt.ul.fc.naofalamosdobruno.parte2.OBrunoSurgiuTaoMaldosoASorrir;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        NaoFalamosDoBrunoOhNaoNaoNao.naoFalamosDoBrunoOhNaoNaoNao();
        NaoFalamosDoBrunoOhNaoNaoNao.naoFalamosDoBrunoMas();
        NaoFalamosDoBrunoOhNaoNaoNao.noDiaDoCasamentoNoDiaDoCasamento();
        NaoFalamosDoBrunoOhNaoNaoNao.estavaAPrepararMeENaoHaviaUmaNuvemNoCeu();
        NaoFalamosDoBrunoOhNaoNaoNao.nenhumaNuvemNoCeu();
        NaoFalamosDoBrunoOhNaoNaoNao.oBrunoSurgiuTaoMaldosoASorrirTrovoes();
        NaoFalamosDoBrunoOhNaoNaoNao.tuContasAHistoriaOuContoEu();
        NaoFalamosDoBrunoOhNaoNaoNao.perdaoMiVidaConta();
        OBrunoDizQueAChuvaVemEComo.oBrunoDizQueAChuvaVemEComoFicouEla();
        OBrunoDizQueAChuvaVemEComo.comACabecaEmAguaFiqueiTrazOGuardaChuvaAbuela();
        OBrunoDizQueAChuvaVemEComo.numFuracaoEuCaseiUmDiaQueNemEntaoLembrei();
        OBrunoDizQueAChuvaVemEComo.naoFalamosDoBrunoNaoNaoNao();
        OBrunoDizQueAChuvaVemEComo.naoFalamosDoBruno();
        NaoFalamosDoBrunoNaoFalamosDo.disseQueOMeuPeixeMorria();
        NaoFalamosDoBrunoNaoFalamosDo.mortoNoNo();
        NaoFalamosDoBrunoNaoFalamosDo.queUmAltoMeIaCrescerPalavrasDeAiNoNo();
        NaoFalamosDoBrunoNaoFalamosDo.disseQueOMeuCabeloIaEmbora();
        NaoFalamosDoBrunoNaoFalamosDo.eJaNaoHaMaisNoNo();
        OBrunoSurgiuTaoMaldosoASorrir.jaEstaAqui();
        OBrunoSurgiuTaoMaldosoASorrir.naoFalemDoBrunoNaoNaoNaoPorQueFaleiEuDoBruno();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
