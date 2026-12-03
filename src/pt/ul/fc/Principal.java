package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.bemcapaz.parte1.EuNaoTeDisse;
import pt.ul.fc.bemcapaz.parte1.EuNaoTeDisse2;
import pt.ul.fc.bemcapaz.parte1.NoMeioDisto;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        EuNaoTeDisse.euNaoTeDisse();
        EuNaoTeDisse.nuncaFuiBemCapaz();
        EuNaoTeDisse.tuNaoMeOuviste();
        EuNaoTeDisse.naoVouVoltarAtras();
        EuNaoTeDisse.euNaoTeDisse2();
        NoMeioDisto.velhosAmigos();
        EuNaoTeDisse2.euNaoTeDisse();
        EuNaoTeDisse2.nuncaFuiBemCapaz2();
        EuNaoTeDisse2.tuNaoMeOuviste2();
        EuNaoTeDisse2.naoVouVoltarAtras2();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
