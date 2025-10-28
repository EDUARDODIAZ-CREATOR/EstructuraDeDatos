package mx.edu.uttt.matrices;

import javax.swing.*;

public class NumSobreFactorial {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar (){
        int valor = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero del factorial:"));

        double vector[] = new double [valor];

        operacion(vector);
        mostrar(vector);
        sumaTotal(vector);
    }
    public static void mostrar(double v[]){
        String resultado = "";

        for (int i = 0; i < v.length; i++) {
            resultado += v[i] + " | ";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }

    public static void sumaTotal(double []v){
        long suma = 0;
        for (int i = 0; i < v.length; i++) {
            if (i == 0){
                suma +=1;
            }else {
                suma += v[i];
            }
        }
        JOptionPane.showMessageDialog(null, suma);
    }

    public static void operacion(double []v){
        int contador = 0;
        for (int i = 0; i < v.length; i++) {
            if (i == 0){
                v[i] = (double) 1 /fact(contador+1);
            }else {
                contador+=2;
                v[i] = (double)  contador/fact(contador);
            }
        }
    }

    public static long fact(int n) {
        if (n<0){
            throw new IllegalArgumentException("El valor no puede ser negativo");
        }

        //caso base
        if (n==1){
            return 1;
        }

        if (n==0){
            return 0;
        }

        //caso general
        return n * fact(n-1);
    }
}
