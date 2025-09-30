package mx.edu.uttt.Producto;

import javax.swing.*;

public class TestProductoVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce la cantidad de productos:"));
        ProductoVector pv = new ProductoVector();

        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menu());

            switch (opcion){
                case "1":
                    if (pv.estalleno())
                    pv.llenarArreglo(llenarProducto());
                    else
                        JOptionPane.showMessageDialog(null, "El vector esta lleno");
                    break;

                case "2":
                    JOptionPane.showMessageDialog(null,pv.imprimir());
                    pv.borrar(BorrarProducto());
                    break;

                case "3":
                    modificar(pv);
                    break;

                case "4":
                    String nombreBuscado = BuscarProducto();
                    JOptionPane.showMessageDialog(null,pv.BuscarNombre(nombreBuscado));
                    break;

                case "5":
                    JOptionPane.showMessageDialog(null,pv.imprimir());
                    break;

                case "6":
                    sentinel = false;
                    JOptionPane.showMessageDialog(null,"Gracias por todo");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }
        }
        while (sentinel);
    }

    public static String menu(){
        return "Menu principal: \n"+
                "1) Agregar Producto \n"+
                "2) Eliminar Producto \n"+
                "3) Moficar Producto\n"+
                "4) Buscar \n"+
                "5) Imprimir Productos \n"+
                "6) salir \n Elegir Opcion:";
    }

    public static void modificar(ProductoVector pv){
        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menuModificar());

            switch (opcion){
                case "1":
                    String nombreBuscado = BuscarProducto();
                    JOptionPane.showMessageDialog(null,pv.ModificarNombre(nombreBuscado));
                    break;
                case "2":
                    String nombreBuscadoPrecio = BuscarProducto();
                    JOptionPane.showMessageDialog(null,pv.ModificarPrecio(nombreBuscadoPrecio));
                    break;
                case "3":
                    String nombreBuscadoExistencia = BuscarProducto();
                    JOptionPane.showMessageDialog(null,pv.ModificarCantidad(nombreBuscadoExistencia));
                    break;
                case "4":
                    sentinel = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }
        }
        while (sentinel);
    }

    public static String menuModificar(){
        return "Menu de Modificacion \n"+
                "1) Nombre \n"+
                "2) Precio \n"+
                "3) Existencia \n"+
                "4) Salir\n"+
                "Elegir Opcion:";
    }

    public static Producto llenarProducto(){

        //se crea el objeto del producto
        Producto producto = new Producto();

        //solicita los valores de las variables de intancia
        String nombre = JOptionPane.showInputDialog("Introduce el nombre del producto");
        int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Introduce la cantidad del producto"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Introduce el precio del producto"));

        //asigna los valores a las variables de intancia del objeto producto
        producto.setNombre(nombre);
        producto.setCantidad(cantidad);
        producto.setPrecio(precio);

        return producto;
    }

    public static String BorrarProducto(){
        String productoBorrar = JOptionPane.showInputDialog("Introduce el nombre del producto que se quiere borrar");
        return productoBorrar;
    }

    public static String BuscarProducto(){
        String nombre = JOptionPane.showInputDialog("Introduce el nombre del producto");
        return nombre;
    }
}
