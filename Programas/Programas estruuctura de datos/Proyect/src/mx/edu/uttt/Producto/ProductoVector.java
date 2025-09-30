package mx.edu.uttt.Producto;

import javax.swing.*;

public class ProductoVector {

    private Producto[] productos;
    private final int tamano=2;

    public ProductoVector() {
        this.productos = new Producto[tamano];
    }

    public ProductoVector(int tamano) {
        if (tamano <= 0)
            this.productos = new Producto[this.tamano];
        else
            productos = new Producto[tamano];
    }

    public void llenarArreglo (Producto productos){
        if(!estalleno()){
            JOptionPane.showMessageDialog(null,"El Vector esta lleno");
        }else {
            this.productos[buscarPosicion()] = productos;
        }
    }

    public boolean estalleno(){
        boolean lleno=false;
        for (Producto productos : this.productos) {
            if(productos==null){
                lleno=true;
                break;
            }
        }
        return lleno;
    }

    public String imprimir() {
        String s = "lista de productos:\n";
        for (int i=0;i<this.productos.length;i++) {
            if (this.productos[i] != null) {


                s += this.productos[i].toString() + "   importe: $" + productos[i].getPrecio() * productos[i].getCantidad() + "\n"+
                "-----------------------------------------------------\n";
            }
        }
        return s;
    }

    private int buscarPosicion (){
        int posicion =0;
        for (int i=0;i<this.productos.length;i++){
            if (this.productos[i]==null){
                posicion= i;
                break;
            }
        }
        return posicion;
    }

    public void borrar (String productoBorrar){
        for (int i=0;i<this.productos.length;i++){
            if (this.productos[i]!=null && productoBorrar.equals(this.productos[i].getNombre())){
                this.productos[i]=null;
                JOptionPane.showMessageDialog(null,"El producto se ha eliminado correctamente");
            }else{
                JOptionPane.showMessageDialog(null,"ha ocurrido un error al borrar");
            }
        }
    }

    public int buscarPocicionNombre(String nombre){
        int posicionNombre=-1;
        for (int i=0;i<this.productos.length;i++){
            if (this.productos[i]!=null && nombre.equals(this.productos[i].getNombre())){
                posicionNombre= i;
                break;
            }
        }
        return posicionNombre;
    }

    public String ModificarNombre(String nombreBuscado){

        int posicion = buscarPocicionNombre(nombreBuscado);

        if (posicion!=-1){
            String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre del producto");

            if (nuevoNombre!=null && !nuevoNombre.isEmpty()){
                this.productos[posicion].setNombre(nuevoNombre);
                return "El Nombre fue actualizado correctamente \n"+this.productos[posicion].toString();
            }else {
                return "Modificacion cancelada";
            }
        }else{
            return "error: producto no encontrado";
        }
    }

    public String ModificarPrecio(String nombreBuscadoPrecio){
        int posicion = buscarPocicionNombre(nombreBuscadoPrecio);

        if (posicion != -1) {
            String precioStr = JOptionPane.showInputDialog(" Ingresa  el nuevo precio:");

            try {
                int nuevoPrecio = Integer.parseInt(precioStr);

                this.productos[posicion].setPrecio(nuevoPrecio);

                if (this.productos[posicion].getPrecio() == nuevoPrecio) {
                    return "La cantidad se modificada correctamente a: \n" + this.productos[posicion].toString();
                } else {
                    return "Error: La cantidad no se modificó.";
                }

            } catch (NumberFormatException e) {
                return "Error: El valor ingresado no es un número válido.";
            }

        } else {
            return "error: producto no encontrado";
        }

    }

    public String ModificarCantidad(String nombreBuscadoExistencia){
        int posicion = buscarPocicionNombre(nombreBuscadoExistencia);

        if (posicion != -1) {
            String cantidadStr = JOptionPane.showInputDialog(" Ingresa  la nueva Cantidad:");

            try {
                int nuevaCantidad = Integer.parseInt(cantidadStr);

                this.productos[posicion].setCantidad(nuevaCantidad);

                if (this.productos[posicion].getCantidad() == nuevaCantidad) {
                    return "El precio se modificada correctamente a: \n" + this.productos[posicion].toString();
                } else {
                    return "Error: La cantidad no se modificó.";
                }

            } catch (NumberFormatException e) {
                return "Error: El valor ingresado no es un número válido.";
            }

        } else {
            return "error: producto no encontrado";
        }
    }

    public String BuscarNombre(String nombre) {
        int punto=buscarPocicionNombre(nombre);
        String resultado = "";
        if (punto != -1) {
            resultado = "El producto se encontrado correctamente\n" +
                    this.productos[punto].toString() + "   importe: $" + productos[punto].getPrecio() * productos[punto].getCantidad();
        } else {
            resultado= "No se ha encontrado el producto";
        }
        return resultado;
    }

    //realiza un programa que calcule el promedio de n valores almacenados en un vector
    //determinar cuales valores son mayores que el promedio, imprimir el promedio
    //el numero de datos mayores al promedio y una lista de valores mayores al promedio
    //

    //realizar un programa la suma del elemento 1 del vector A con el elemento 1 del vector B y asi sucesivamente hasta n
    //almacenar el resultado en un vector C y mostrar el resultante

}
