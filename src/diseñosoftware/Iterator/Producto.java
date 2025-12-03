/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.Iterator;

/**
 *
 * @author HP
 */
public class Producto {
    private final String nombre;
    private final String estado;

    public Producto(String nombre, String estado){
        this.nombre = nombre;
        this.estado = estado;
    }

    public String getEstado(){
        return estado;
    }

    public String getNombre(){
        return nombre;
    }

    @Override
    public String toString() {
        return String.format("Producto[nombre=, estado=]", nombre, estado);
    }
}
