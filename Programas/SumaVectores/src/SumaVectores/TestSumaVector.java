package SumaVectores;

import javax.swing.*;

public class TestSumaVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar() {
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el tamaño de los vectores"));
        SumaVector sv1 = new SumaVector(tamanio);
        SumaVector sv2 = new SumaVector(tamanio);
        SumaVector sv3 = new SumaVector(tamanio);

        JOptionPane.showMessageDialog(null, "Llenando Vector 1:");
        sv1.llenarVector();

        JOptionPane.showMessageDialog(null, "Llenando Vector 2:");
        sv2.llenarVector();

        sv3.SumarVector(sv1,sv2);

        String resultadoFinal = sv3.MostrarResultado(sv1,sv2);
        JOptionPane.showMessageDialog(null, resultadoFinal);
    }
}
