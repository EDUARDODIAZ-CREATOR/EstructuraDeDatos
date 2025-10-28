package mx.edu.uttt.matrices;

import javax.swing.*;

public class OperacionesMatrices{
    private double [][] m;

    public OperacionesMatrices(int numFilas, int numColumnas){
        if(validarTamanio(numFilas) && validarTamanio(numColumnas)){
            m = new double[numColumnas][numColumnas];
        }else{
            m = new double[2][2];
        }
    }

    private boolean validarTamanio(int tamanio){
        return tamanio > 0;
    }

    public double[][] getM(){
        return this.m;
    }

    public void setM(double[][] m){
        if(!(m.length == this.m.length && m[0].length == this.m[0].length))
            return;
        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[i].length; j++){
                this.m[i][j] = m[i][j];
            }
        }
    }

    public void imprimir(){
        String salida = "";
        for(double[] fila : this.m){
            for (double valor : fila){
                salida += valor + " | ";
            }
            salida += "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    private boolean validarMatrices(){
        return this.m.length == this.m[m.length-1].length;
    }

    public double sumarDiagonal() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");

        int i = 0;
        double suma = 0.0;

        while(i < m.length){
            for(int j = 0; j < m[i].length; j++){
                if (i==j){
                    suma += this.m[i][j];
                }
            }
            i++;
        }
        return suma;
    }

    public double sumarDiagonal2() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");
        double suma = 0.0;

        for(int i = 0; i < m.length; i++){
            suma += this.m[i][i];
        }
        return suma;
    }

    public double sumarDiagonalInversa() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");

        double suma = 0.0;
        int j = 0;
        for(int i = 0; i < m.length; i--){
            suma += this.m[i][j];
            j++;
        }
        return suma;
    }

    public double sumarDiagonalInversa2() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");

        double suma = 0.0;
        int j = m.length;

        for(int i = 0; i < m.length; i++){
            suma += this.m[i][j-1];
            j--;
        }
        return suma;
    }

    public double sumarDiagonalInversa3() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");

        double suma = 0.0;
        int j = 0;
        for(int i = 0; i < m.length; i--){
            suma += this.m[j][i];
            j++;
        }
        return suma;
    }

    public double sumarDiagonalInversa4() throws Exception{
        if(!(validarMatrices()))
            throw new Exception("La matriz no es cuadrada");

        double suma = 0.0;
        for(int i = 0; i < m.length; i++){
            suma += this.m[i][m.length-i-1];
        }
        return suma;
    }

    public double [] sumarFilas(){
        double suma;
        double [] fila = new double[this.m.length];

        for(int i = 0; i < this.m.length; i++){
            suma = 0 ;
            for(int j = 0; j < this.m[i].length; j++){
                suma += this.m[i][j];
            }
            fila[i] = suma;
        }
        return fila;
    }

    public double [] sumarFilas2(){
        // El array de resultados tiene el tamaño del número de filas.
        double [] sumasPorFila = new double[this.m.length];

        for(int i = 0; i < this.m.length; i++){
            // CLAVE: La suma se reinicia a 0.0 para CADA fila.
            double sumaFilaActual = 0.0;
            for(int j = 0; j < this.m[i].length; j++){
                sumaFilaActual += this.m[i][j];
            }
            sumasPorFila[i] = sumaFilaActual;
        }
        return sumasPorFila;
    }

    public double [] sumarColumnas() {
        double suma = 0.0;
        double [] columnas = new double[m.length];

        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[i].length; j++){
                suma += this.m[j][i];
            }
            columnas[i]=suma;
            suma = 0 ;
        }
        return columnas;
    }

    public void imprimirM(){
        String salida = "";
        String salida2 = "";

        double[] fila = sumarFilas();
        double[] columnas = sumarColumnas();

        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[i].length; j++){
                salida += m[i][j] + " | ";
            }
            salida += "       "+fila[i] + " | ";
            salida += "\n";
        }

        for(int i = 0; i < m.length; i++){
            salida2 += columnas[i] + " | ";
        }

        JOptionPane.showMessageDialog(null, salida +"\n"+ salida2);
    }

    public void sumarMatrices(double[][] m1, double[][] m2){
        if (m1.length != m2.length || m1[0].length != m2[0].length) {
            JOptionPane.showMessageDialog(null, "Las matrices no tienen el mismo tamaño");
            return;
        }

        double[][] resultado = new double[m1.length][m1[0].length];

        for(int i = 0; i < m1.length; i++){
            for(int j = 0; j < m1[0].length; j++){
                resultado[i][j] = m1[i][j] + m2[i][j];
            }
        }

        String salida = "";
        for(int i = 0; i < m1.length; i++){
            for(int j = 0; j < m1[0].length; j++){
                salida += resultado[i][j] + " | ";
            }
            salida += "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

    public void restarMatrices(double[][] m1, double[][] m2){
        if (m1.length != m2.length || m1[0].length != m2[0].length) {
            JOptionPane.showMessageDialog(null, "Las matrices no tienen el mismo tamaño");
            return;
        }

        double[][] resultado = new double[m1.length][m1[0].length];

        for(int i = 0; i < m1.length; i++){
            for(int j = 0; j < m1[0].length; j++){
                resultado[i][j] = m1[i][j] - m2[i][j];
            }
        }

        String salida = "";
        for(int i = 0; i < m1.length; i++){
            for(int j = 0; j < m1[0].length; j++){
                salida += resultado[i][j] + " | ";
            }
            salida += "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
    }



    public void multiplicarMatrices(double[][] m1, double[][] m2){
        String salida = "";
        int filas = m1.length;
        int columnas = m2[0].length;
        int n = m1[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    resultado[i][j] += m1[i][k] * m2[k][j];
                }
                salida += resultado[i][j] + " | ";
            }
            salida += "\n";
        }

        JOptionPane.showMessageDialog(null, salida);
    }

    public void calcularTranspuesta(){
        String salida = "";

        for(int i = 0; i < m.length; i++){
            for(int j = 0; j < m[i].length; j++){
                salida += m[j][i] + " | ";
            }
            salida += "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
    }

}






