package mx.edu.uttt.matrices;

import javax.swing.*;

public class RecorridoImpresion {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int [][] matri = new int[solicitarNumeroDeFilas()][solicitarNumeroDeColumnas()];
        llenar(matri);
        imprimir4(matri);

    }

    public static int solicitarNumeroDeFilas(){
        boolean sentinel = true;
        int numFila = 0;
        do {
            try{
                numFila = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de filas"));

                if (numFila>0){
                    sentinel = false;
                }else
                    JOptionPane.showMessageDialog(null,"Introduce un numero de filas mayor a que 0");

            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null,"El valor debe ser un entero");
            }
        }while (sentinel);

        return numFila;
    }

    public static int solicitarNumeroDeColumnas(){
        boolean sentinel = true;
        int numColu = 0;
        do {
            try{
                numColu = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de filas"));

                if (numColu>0){
                    sentinel = false;
                }else
                    JOptionPane.showMessageDialog(null,"Introduce un numero de filas mayor a que 0");

            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null,"El valor debe ser un entero");
            }
        }while (sentinel);

        return numColu;
    }

    public static int solicitarValor(){
        int valor = 0;
        boolean sentinel = true;

        do {
            try{
                valor = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor"));
                sentinel = false;
            }catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null,"El valor debe ser un numero");
            }
        }while (sentinel);

        return valor;
    }

    public static void llenar( int [][] ma ){
        for (int i = 0; i < ma.length; i++) {
            for (int j = 0; j < ma[i].length; j++) {
                ma[i][j] = solicitarValor();
            }
        }
    }
    public static void Imprimir( int [][] maatrix ){
        int i=0;
        int j=0;
        String salida = "";
        while(i<maatrix.length){
            j = 0;
            while(j<maatrix[i].length){

                j++;
            }
            salida += "\n";
            i++;
        }

        JOptionPane.showMessageDialog(null, salida);
    }

    public void imprimir2(int [][] matrix ){
        int i=0, j=0;
        String salida = "";

        do{
            do{
                salida += matrix[i][j] + "  " ;
                j++;
            }while (j < matrix[i].length);
            salida += "\n";
            j = 0;
            i++;
        }while (i<matrix.length);

        JOptionPane.showMessageDialog(null, salida);
    }

    public static void imprimir3(int [][] matrix ){
        String salida = "";
        int j=0;

        for (int i = 0; i < matrix.length; i++) {
            while (j < matrix[i].length){
                salida += matrix[i][j] + "  " ;
                j++;
            }
            j=0;
        }

        JOptionPane.showMessageDialog(null, salida);
    }

    public static void imprimir4(int [][] kiss ){
        String salida = "";
        //en una matriz cada fila es un arreglo unidimensional (vector)
        for (int [] fila : kiss) {
            for(int valor : fila){
                salida += valor + "  " ;
            }
            salida += "\n";
        }

        JOptionPane.showMessageDialog(null, salida);
    }
}
