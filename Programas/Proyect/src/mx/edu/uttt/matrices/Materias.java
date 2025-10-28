package mx.edu.uttt.matrices;

import javax.swing.*;

public class Materias {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar() {
        int materias = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de materias:"));
        int Alumnos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de alumnos:"));

        double [][] matris = new double[Alumnos][materias];
        double [] promedioAlumnos = new double[Alumnos];
        double [] promedioMaterias = new double[materias];

        LlenarMatrices(matris);
        PromedioA(promedioAlumnos, matris);
        PromedioM(promedioMaterias, matris);
        JOptionPane.showMessageDialog(null,mostrarMatris(matris,promedioAlumnos , promedioMaterias));
    }

    public static void LlenarMatrices(double matris [][]) {

        for (int i = 0; i < matris.length; i++) {
            for (int j = 0; j < matris[0].length; j++) {
                matris[i][j] = Math.round(Math.random() * 10 * 10.0) / 10.0;
            }
        }
    }

    public static void PromedioA(double [] promedioAlumnos, double [][] matris) {
        int contador = 0;
        double promedio = 0;
        for (int i = 0; i < matris.length; i++) {
            for (int j = 0; j < matris[0].length; j++) {
                contador++;
                promedio += matris[i][j];
            }
            promedioAlumnos[i] += promedio / contador;
            promedio = 0;
            contador = 0;
        }
    }

    public static void PromedioM(double [] promedioMaterias, double [][] matris) {
        int contador = 0;
        double promedio = 0;
        for (int i = 0; i < matris[0].length; i++) {
            for (int j = 0; j < matris.length; j++) {
                contador++;
                promedio += matris[j][i];
            }
            promedioMaterias[i] += promedio / contador;
            promedio = 0;
            contador = 0;
        }
    }

    public static String mostrarMatris(double matris [][], double promedioA[] , double promedioM[]) {
        String resultado = "";

        for (int i = 0; i < matris.length; i++) {
            for (int j = 0; j < matris[0].length; j++) {
                resultado += matris[i][j] + " | ";
            }
            resultado += "      "+promedioA[i] + " | ";
            resultado += "\n";
        }
        resultado += "\n";

        for (int i = 0; i < promedioM.length; i++) {
            resultado += promedioM[i] + " | ";
        }

        return resultado;
    }

}



