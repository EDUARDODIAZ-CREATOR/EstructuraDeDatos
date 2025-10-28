package mx.edu.uttt.matrices;

import javax.swing.*;

public class TestOperacionesMatrices {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar() {

        int filas = obtenerTamanio();
        int columnas = obtenerTamanio();

        double[][] m1 = new double[filas][columnas];
        double[][] m2 = new double[filas][columnas];

        OperacionesMatrices oper = new OperacionesMatrices(filas, columnas);

        llenarMatriz(m1);
        oper.setM(m1);

        try {
            JOptionPane.showMessageDialog(null,oper.sumarDiagonal());
        } catch (Exception e) {
            System.out.println(e);
        }
        oper.imprimir();
        oper.imprimirM();


        OperacionesMatrices oper2 = new OperacionesMatrices(filas, columnas);

        llenarMatriz(m2);
        oper2.setM(m2);

        oper2.imprimir();


        OperacionesMatrices oper3 = new OperacionesMatrices(filas, columnas);

        String Mensaje = "Suma (1) \n Resta (2) \n Multiplicacion (3) \n Traspuesta (4) \n";


        int caso =Integer.parseInt(JOptionPane.showInputDialog(Mensaje+"Que quiere hacer?"));
        switch (caso){
            case 1:
                oper3.sumarMatrices(oper.getM(), oper2.getM());
                break;
            case 2:
                oper3.restarMatrices(oper.getM(), oper2.getM());
                break;
            case 3:
                oper3.multiplicarMatrices(oper.getM(), oper2.getM());
                break;
            case 4:
                oper.calcularTranspuesta();
                oper2.calcularTranspuesta();
                break;

        }
//        try {
//            JOptionPane.showMessageDialog(null,oper.sumarDiagonalInversa());
//        }catch (Exception e){
//            System.out.println(e);
//        }


    }

    public static int obtenerTamanio (){
        int valor = 0;
        boolean sentinel = true;
        do {
            try {
                valor =
                        Integer.parseInt(
                                JOptionPane.showInputDialog("Ingresa el tamaño"));
                if(valor > 0){
                    sentinel = false;
                }else{
                    JOptionPane.showMessageDialog(null,
                            "El valor debe ser mayor que cero");
                }
            } catch (NumberFormatException ex) {
                System.out.println("El valor debe ser un número");
            }
        }while(sentinel);

        return valor;
    }

    public static void llenarMatriz (double [][] matrix){
        int i=0, j=0;
        boolean sentinel = false;
        do{
            do{
                do{
                    try{
                        matrix[i][j] = Double.parseDouble(
                                JOptionPane.showInputDialog("Ingresa el valor"));
                        sentinel = false;
                    }catch (NumberFormatException ex){
                        JOptionPane.showMessageDialog(null,
                                "El valor debe ser un número");
                    }
                }while(sentinel);
                j++;
            }while(j<matrix[i].length);
            j=0;
            i++;
        }while(i<matrix.length);
    }


}
