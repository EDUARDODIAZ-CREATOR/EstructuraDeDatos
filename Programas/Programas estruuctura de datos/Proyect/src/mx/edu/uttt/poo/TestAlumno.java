package mx.edu.uttt.poo;
import javax.swing.JOptionPane;
public class TestAlumno {

    public static void main(String[] args) {
        Alumno a1 = new Alumno();

        String nombre = "", colorPiel= "";
        int edad = 0;
        char sexo = '\0';

        nombre = JOptionPane.showInputDialog("Introduzca el nombre ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Introduzca el edad "));
        sexo = JOptionPane.showInputDialog("Introduce el sexo h/m").charAt(0);
        colorPiel = JOptionPane.showInputDialog("Introduzca el color piel (blanco/negro)");

        a1.setNombre(nombre);
        a1.setEdad(edad);
        a1.setSexo(sexo);
        a1.setColorPiel(colorPiel);

        String salida = "resultado: \n" + "Nombre" + a1.getNombre() +
                                        "\n Edad" + a1.getEdad() +
                                        "\n Sexo" + a1.getSexo() +
                                        "\n color de piel "+a1.getColorPiel();

        JOptionPane.showMessageDialog(null, salida);
        JOptionPane.showMessageDialog(null, "Resultado: " + a1);
    }
}
