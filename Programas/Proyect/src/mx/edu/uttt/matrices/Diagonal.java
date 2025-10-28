package mx.edu.uttt.matrices;

import javax.swing.*;

public class Diagonal {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int filas = tamanio();
        int columnas = tamanio();
        int matris[][] = new int[filas][columnas];


        llenarMatriz(matris);
        MostrarMatriz(matris);
        SumarArribaYAbajoDiagonal(matris);

    }
    public static void SumarArribaYAbajoDiagonal(int m[][]) {
        int sumaArriba = 0;
        int sumaAbajo = 0;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (i < j) {
                    sumaArriba += m[i][j];
                } else if (i > j) {
                    sumaAbajo += m[i][j];
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Suma arriba de la diagonal: " + sumaArriba);
        JOptionPane.showMessageDialog(null,"Suma abajo de la diagonal: " + sumaAbajo);
    }

    public static void MostrarMatriz (int m[][]){
        String salida = "";

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                salida += m[i][j] + " | ";
            }
            salida += "\n";
        }
        JOptionPane.showMessageDialog(null,salida);
    }

    public static void llenarMatriz(int m[][]){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                m[i][j] = (int) (Math.round(Math.random() * 10 * 10.0) / 10.0);
            }
        }
    }

    public static int tamanio(){
        int valor = 0;
        boolean sentinel = true;

        do {
            try{
                valor=Integer.parseInt(JOptionPane.showInputDialog("Ingresa el tamaño"));
                if(valor > 0){
                    sentinel = false;
                }else{
                    JOptionPane.showMessageDialog(null,
                            "El valor debe ser mayor que cero");
                }
            }catch (NumberFormatException ex) {
                System.out.println("El valor debe ser un número");
            }
        }while(sentinel);

        return valor;
    }

//    do {
//        int filas = tamanio();
//        int columnas = tamanio();
//
//        if (filas == columnas) {
//
//            sentinel = false;
//        }else {
//            JOptionPane.showMessageDialog(null,"Ingresa medidas iguales");
//        }
//    }while (sentinel);
}
