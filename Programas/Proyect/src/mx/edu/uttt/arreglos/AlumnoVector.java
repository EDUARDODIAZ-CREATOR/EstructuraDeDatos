package mx.edu.uttt.arreglos;
import mx.edu.uttt.poo.Alumno;

import javax.swing.*;

public class AlumnoVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int tamanio=0;

        tamanio=solicitarTamañnio();
        Alumno [] alumnos = new Alumno[tamanio];
        llenarAlumno(alumnos);
        menu(alumnos);
    }

    public static void menu(Alumno [] alumnos){
        boolean sentinel = false;
        String menu= "==== Menu ====\n"+
                "1)Llenar Vector \n"+
                "2)Imprimir Vector \n"+
                "3)Salir"+
                "Elegir una opcion", opcion="";

        do {
            opcion=JOptionPane.showInputDialog(menu);
            switch (opcion) {
                case "1":
                    llenarAlumno( alumnos);
                    break;
                case "2":
                    imprimir(alumnos);
                    break;
                case "3":
                    sentinel = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion no valida");
            }
        }while (sentinel);
    }

    public static int solicitarTamañnio(){
        return Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero del alumnos"));
    }

    public static void llenarAlumno (Alumno [] alumnos){
        for (int i = 0; i < alumnos.length; i++) {
            Alumno a1 = new Alumno();
            a1.setNombre(JOptionPane.showInputDialog("Introduce el nombre del alumno"));
            a1.setSexo(JOptionPane.showInputDialog("Introduce el sexo").charAt(0));
            a1.setEdad(Integer.parseInt(JOptionPane.showInputDialog("Introduce el edad")));
            a1.setColorPiel(JOptionPane.showInputDialog("Introduce el color piel"));

            alumnos[i] = a1;
        }
    }

    public static void imprimir(Alumno [] alumnos){

        if(alumnos[0] != null){
            String salida = "Datos del alumno:\n";
            for(Alumno alumno : alumnos){
                salida+="Nombre: "+alumno.getNombre()+"\n"
                        +"Sexo: "+alumno.getSexo()+"\n"
                        +"Edad: "+alumno.getEdad()+"\n"
                        +"Color de piel: "+alumno.getColorPiel()+"\n";
            }
            System.out.println(salida);
            return;
        }
        JOptionPane.showMessageDialog(null,"No existe aliumnos registrados");

    }

    public static void imprimir2(Alumno [] alumnos){
        String salida = "Datos del alumno:\n";
        for(Alumno alumno : alumnos){
            salida += alumno+ "\n";
        }
    }
}
