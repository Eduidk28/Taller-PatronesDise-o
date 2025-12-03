/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.Iterator;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class Empresa {
    public static void main(String[] args) {
        Producto producto1  = new Producto("Producto1",  "Disponible");
        Producto producto2  = new Producto("Producto2",  "Disponible");
        Producto producto3  = new Producto("Producto3",  "Disponible");
        Producto producto4  = new Producto("Producto4",  "Disponible");
        Producto producto5  = new Producto("Producto5",  "DisponibleT");
        Producto producto6  = new Producto("Producto6",  "DisponibleT");
        Producto producto7  = new Producto("Producto7",  "Fallido");
        Producto producto8  = new Producto("Producto8",  "Fallido");
        Producto producto9  = new Producto("Producto9",  "Fallido");
        Producto producto10 = new Producto("Producto10", "Reparacion");
        Producto producto11 = new Producto("Producto11", "Reparacion");

        List<Producto> productos = new ArrayList<>();
        productos.add(producto1);
        productos.add(producto2);
        productos.add(producto3);
        productos.add(producto4);
        productos.add(producto5);
        productos.add(producto6);
        productos.add(producto7);
        productos.add(producto8);
        productos.add(producto9);
        productos.add(producto10);
        productos.add(producto11);

        // Crear bodega 
        Bodega bodega = new Bodega(productos);

        // Usando createIterator
        Iterator iterDisponibles = bodega.createIterator("Disponible");
        System.out.println("Productos Disponibles:");
        while(iterDisponibles.hasNext()) {
            Producto p = iterDisponibles.getNext();
            System.out.println(p.getNombre());
        }

        System.out.println("----------------------------------------------------------------");
        Iterator iterDisponiblesT = bodega.createIterator("DisponibleT");
        System.out.println("Productos Disponibles Tienda:");
        while(iterDisponiblesT.hasNext()) {
            System.out.println(iterDisponiblesT.getNext().getNombre());
        }

        System.out.println("----------------------------------------------------------------");
        Iterator iterFallidos = bodega.createIterator("Fallido");
        System.out.println("Productos Fallidos:");
        while(iterFallidos.hasNext()) {
            System.out.println(iterFallidos.getNext().getNombre());
        }

        System.out.println("----------------------------------------------------------------");
        Iterator iterReparacion = bodega.createIterator("Reparacion");
        System.out.println("Productos en Reparacion:");
        while(iterReparacion.hasNext()) {
            System.out.println(iterReparacion.getNext().getNombre());
        }
    }
}
