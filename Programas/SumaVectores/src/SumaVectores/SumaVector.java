package SumaVectores;

import javax.swing.*;

public class SumaVector {

    private Vector[] vector;
    public final int tamano;

    public SumaVector(int tamanio) {
        tamano = tamanio;
        this.vector = new Vector[tamano];

        for (int i = 0; i < tamano; i++) {
            this.vector[i] = new Vector();
        }
    }

    public void llenarVector() {
        int nume;
        String User;
        for (int i = 0; i < vector.length; i++) {
            User = JOptionPane.showInputDialog("Ingresa el numero "+(i+1)+" del vector:");

            try {
                nume = Integer.parseInt(User);
                this.vector[i].setNum(nume);

            }catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "El numero "+(i+1)+" no es valid");
                this.vector[i].setNum(0);
            }
        }
    }

    public void SumarVector(SumaVector sv1 , SumaVector sv2) {
        if (sv1.tamano != sv2.tamano) {
            JOptionPane.showMessageDialog(null, "Error: Los vectores deben ser del mismo tamaño para sumar.");
            return;
        }
        for (int i = 0; i < vector.length; i++) {

            int valor1 = sv1.vector[i].getNum();
            int valor2 = sv2.vector[i].getNum();

            int resultadoSuma = valor1 + valor2;

            this.vector[i].setNum(resultadoSuma);
        }
        JOptionPane.showMessageDialog(null, "Suma de vectores realizada con éxito.");
    }

    public String MostrarResultado(SumaVector sv1 , SumaVector sv2){

        String Vector1 = "";
        String Vector2 = "";
        String Vector3 = "";

        for (int i = 0; i < sv1.vector.length; i++) {
            Vector1 += sv1.vector[i].toString();
        }

        for (int i = 0; i < sv2.vector.length; i++) {
            Vector2 += sv2.vector[i].toString();
        }

        for (int i = 0; i < vector.length; i++) {
            Vector3 += sv1.vector[i].toString()+"+"+sv2.vector[i].toString()+"="+this.vector[i].toString();
        }

        return Vector1 +"\n" + Vector2 +"\n" + Vector3;
    }
}
