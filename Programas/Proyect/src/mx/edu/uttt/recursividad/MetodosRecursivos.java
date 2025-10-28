package mx.edu.uttt.recursividad;

import javax.swing.*;

public class MetodosRecursivos {
    public static void main(String[] args) {

        try{
            int n = Integer.parseInt(JOptionPane.showInputDialog("Introduce n"));
            JOptionPane.showMessageDialog(null,"el factorias de "+n+" = " +fact(n));
        }catch (IllegalArgumentException ex){
            JOptionPane.showMessageDialog(null,ex.getMessage());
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

//    public static int sumaNumeros (int n){
//
//    }
}
