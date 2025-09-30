package PromedioVectores;

import javax.swing.*;

public class PromedioVector {
    private Vector[] Vector1;

    public PromedioVector(int largo) {
        int tamanio = largo;
        this.Vector1 = new Vector[tamanio];

        for (int i = 0; i < tamanio; i++) {
            this.Vector1[i] = new Vector();
        }
    }

    public void llenarVector() {
        int nume;
        String User;
        for (int i = 0; i < Vector1.length; i++) {
            User = JOptionPane.showInputDialog("Ingresa el numero "+(i+1)+" del vector:");

            try {
                nume = Integer.parseInt(User);
                this.Vector1[i].setNumero(nume);

            }catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "El numero "+(i+1)+" no es valid");
                this.Vector1[i].setNumero(0);
            }
        }
    }

    public double PromedioVector() {
        double suma = 0;
        double promedio;
        for (int i = 0; i < Vector1.length; i++) {
            suma += this.Vector1[i].getNumero();
        }
        promedio = suma / Vector1.length;

        return promedio;
    }

    public int MayorPromedio(){
        int Cantidad = 0;
        double promedio = PromedioVector();

        for (int i = 0; i < Vector1.length; i++) {
            if (promedio > Vector1[i].getNumero()) {
                Cantidad += 1;
            }
        }
        return Cantidad;
    }

    public String MayorPromedioString(){
        String Cantidad = "";
        double promedio = PromedioVector();
        for (int i = 0; i < Vector1.length; i++) {
            if (promedio < Vector1[i].getNumero()) {
                Cantidad += Vector1[i].getNumero() + ", ";
            }
        }
        return Cantidad;
    }

    public String Resultados(){
        String Resultado = "El promedio del vector es: "+PromedioVector()
                        +"\nCantidad de numeros mayores al promedio: "+MayorPromedio()
                        +"\nNumeros mayores al promedio: "+MayorPromedioString();

        return Resultado;
    }
}
