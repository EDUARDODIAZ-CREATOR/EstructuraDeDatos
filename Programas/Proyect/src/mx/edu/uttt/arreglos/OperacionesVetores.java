package mx.edu.uttt.arreglos;

import javax.swing.*;
import java.sql.SQLOutput;

public class OperacionesVetores {
    private double [] vector;
    private final int tamano = 5;


    public OperacionesVetores(){
        vector = new double[tamano];
    }

    public OperacionesVetores(double [] vector){
        this.vector = new double[vector.length];
        llenarVector(vector);
    }

    public void llenarVector (double [] vector){
        for (int i=0; i<vector.length; i++){
            this.vector[i] = vector[i];
        }
    }

    public void llenarVector (){
        int i=0;

        do {
            this.vector[i] = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de la pocicion [ " +(i+1)+" ]"));
            i++;
        }while (i<this.vector.length);
    }

    public void imprimir (){
        this.toString();
    }

    public double sumarElementos(double [] vector){
        double suma = 0;
        for (int i=0; i<vector.length; i++){
            suma += vector[i];
        }
        return suma;
    }

    public double obtenerValorMaximo (){
        double max = 0;
        for (int i=0; i<vector.length; i++){
            if (max < vector[i]){
                max = vector[i];
            }
        }
        return max;
    }

    public double obtenerValorMinimo (){
        double min = 0;
        for (int i=0; i<vector.length; i++){
            if (min > vector[i]){
                min = vector[i];
            }
        }
        return min;
    }

    public void CambiarTamanioArreglo (int tamanio){

        if (vector.length >= tamanio){
            double temp[] = new double[tamanio];
            for (int i = 0; i < this.vector.length; i++) {
                temp[i] = vector[i];
            }
            temp = null;

            return;
        }
        System.out.println("No se puede crear en arreglo mas pequeño que el arreglo");

    }

    public boolean compararArreglos(double [] vector){

        boolean isEquals = true;

        if (this.vector.length != vector.length){
            isEquals = false;
        }else{
            for(int i =0; i<vector.length && isEquals; i++){
                if(vector[i] != this.vector[i]){
                    isEquals = false;
                }
            }
        }
        return isEquals;
    }

    @Override
    public String toString() {
        String salida="";
        for (double valor : this.vector){
            salida+="| "+valor+" |";
        }
        return salida;
    }
}
