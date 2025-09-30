package PromedioVectores;

import javax.swing.*;

public class TestPromedioVector {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar() {
        double promedio = 0;
        int NumerosMayores = 0;
        String Resultado = "";
        int largo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el largo del arreglo"));
        PromedioVector proAR = new PromedioVector(largo);

        proAR.llenarVector();

        Resultado=proAR.Resultados();
        JOptionPane.showMessageDialog(null, Resultado);
    }
}
