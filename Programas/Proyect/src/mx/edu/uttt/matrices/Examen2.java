package mx.edu.uttt.matrices;

import javax.swing.*;

public class Examen2 {
    public static void main(String[] args) {
        ininiar();
    }

    public static void ininiar(){
        int alumnos = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la cantidad de personas"));

        int matriz[][] = new int[alumnos][5];

        llenar(matriz);
        mostrarMatriz(matriz);
        mejoresCalificaciones(matriz);
    }


    public static void mostrarMatriz(int m[][]){
        String mensaje = "";
        int suma = 0;
        double promedio = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                mensaje += m[i][j] + " | ";
                suma += m[i][j];
            }
            promedio = suma / m[i].length;
            mensaje += "       "+promedio;
            mensaje += "\n";
            promedio = 0;
            suma = 0;
        }
        JOptionPane.showMessageDialog(null,mensaje);
    }

    public static void llenar(int m[][]){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                m[i][j] = (int)(Math.random() * 10) + 1;
            }
        }
    }

    public static void mejoresCalificaciones(int m[][]) {
        int mejor1 = 0, mejor3 = 0, mejor5 = 0;
        String lista1 = "", lista3 = "", lista5 = "";

        for (int i = 0; i < m.length; i++) {
            if (m[i][0] > mejor1) mejor1 = m[i][0];
            if (m[i][2] > mejor3) mejor3 = m[i][2];
            if (m[i][4] > mejor5) mejor5 = m[i][4];
        }

        for (int i = 0; i < m.length; i++) {
            if (m[i][0] == mejor1) lista1 += "Alumno " + (i + 1) + "\n";
            if (m[i][2] == mejor3) lista3 += "Alumno " + (i + 1) + "\n";
            if (m[i][4] == mejor5) lista5 += "Alumno " + (i + 1) + "\n";
        }

        String resultado =
                " MEJORES CALIFICACIONES \n" +
                        "Mejor en el 1er examen: " + mejor1 + "\n" +
                        "   Estudiante(s):\n" + lista1 + "\n" +
                        "Mejor en el 3er examen: " + mejor3 + "\n" +
                        "   Estudiante(s):\n" + lista3 + "\n" +
                        "Mejor en el 5to examen: " + mejor5 + "\n" +
                        "   Estudiante(s):\n" + lista5;

        JOptionPane.showMessageDialog(null, resultado);
    }
}
