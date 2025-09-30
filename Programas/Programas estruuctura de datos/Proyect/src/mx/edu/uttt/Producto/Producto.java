package mx.edu.uttt.Producto;

import javax.swing.*;
import java.util.Locale;

public class Producto {

    private String nombre;
    private double precio;
    private int cantidad;

    public Producto() {
        this.nombre = "Sin Nombre";
        this.cantidad = 0;
        this.precio = 0;
    }

    public Producto(String nombre, double precio, int cantidad) {
        this.setNombre(nombre);
        this.setPrecio(precio);
        this.setCantidad(cantidad);
    }

    //metodo get y set
    public String getNombre() {
        return this.nombre;
    }

    //metodo mutador
    public void setNombre(String nombre) {
        this.nombre = nombre.toUpperCase();
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad >= 0) {
            this.cantidad = cantidad;
        }
    }
    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0.0) {
            this.precio = precio;
        }

    }

    public String toString() {
        return "Nombre del Producto: " + this.nombre+
                "\nCantidad del Producto: " + this.cantidad+
                "\nPrecio" + this.precio;
    }



}
