package mx.edu.uttt.matrices;

import javax.swing.*;

public class Letras {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar() {
        String palabraJ = JOptionPane.showInputDialog("Ingrese el primer palabra");

        char palabraS[] = palabraJ.toCharArray();


        char[][] palabras = {
                {'G', 'A', 'T', 'O', 'S'},
                {'C', 'A', 'S', 'A', 'S'},
                {'P', 'E', 'R', 'R', 'O'}
        };

        ChecarPalabra(palabraS,palabras);
    }

    public static void ChecarPalabra(char palabra[], char palabras[][]) {

        int longitud = palabras[0].length;

        if (palabra.length != longitud) {
            JOptionPane.showMessageDialog(null, "Ingresa una palabra debe ser " + longitud + " letras");
            return;
        }


        for (int i = 0; i < palabras.length; i++) {

            boolean check = true;

            for (int j = 0; j < longitud; j++) {

                if (palabra[j] != palabras[i][j]) {
                    check = false;
                    break;
                }
            }
            if (check == true) {
                JOptionPane.showMessageDialog(null, "¡Tu palabra se encontró con éxito en la fila: " + (i + 1) + "!");
                return;
            }
        }
    }
}
