/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mhv6;

/**
 *
 * @author tarde
 */
public class Helado {
    
    private String posicion;
    private String nombre;
    double precio;
    private String tipo;
    int cantidad;

    //Constructor
    public Helado(String posicion, String nombre, double precio, String tipo, int cantidad) {
        this.posicion = posicion;
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }    
            
   
    // Getters y Setters
    public String getPosicion() {
        return posicion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int resta) {
        this.cantidad = this.cantidad + -resta;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    //toString
    @Override
    public String toString() {
        return nombre + " (" + tipo + ") | Precio: " + precio + "E | Stock: " + cantidad;
    }
}
