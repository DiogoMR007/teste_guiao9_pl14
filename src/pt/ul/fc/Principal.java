package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.lisboameninaemoca.parte1.NoCasteloPonhoUmCotovelo;
import pt.ul.fc.lisboameninaemoca.parte2.LisboaMeninaEMocaMenina2;
import pt.ul.fc.lisboameninaemoca.parte2.NoTerreiroEuPassoPorTi;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        NoCasteloPonhoUmCotovelo.noCasteloPonhoUmCotovelo();
        NoCasteloPonhoUmCotovelo.emAlfamaDescansoOOlhar();
        NoTerreiroEuPassoPorTi.aguardenteDeVidaEMedronho();
        NoTerreiroEuPassoPorTi.queMeFazCantar();
        LisboaMeninaEMocaMenina2.lisboaMeninaEMocaMenina();
        LisboaMeninaEMocaMenina2.daLuzQueOsMeusOlhosVeemTaoPura();
        LisboaMeninaEMocaMenina2.teusSeiosSaoAsColinasVarina();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
