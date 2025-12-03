/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.Iterator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author HP
 */
public class Bodega implements IterableCollection {
    private final List<Producto> productos;

    public Bodega(Collection<Producto> productos) {
        if (productos == null) this.productos = new ArrayList<>();
        else this.productos = new ArrayList<>(productos);
    }

    public Producto[] getDisponibles() {
        List<Producto> list = new ArrayList<>();
        for (Producto p : productos) {
            if ("Disponible".equalsIgnoreCase(p.getEstado())) list.add(p);
        }
        return list.toArray(Producto[]::new);
    }

    public Producto[] getFalla() {
        List<Producto> list = new ArrayList<>();
        for (Producto p : productos) {
            if ("Fallido".equalsIgnoreCase(p.getEstado())) list.add(p);
        }
        return list.toArray(Producto[]::new);
    }

    public Producto[] getReparacion() {
        List<Producto> list = new ArrayList<>();
        for (Producto p : productos) {
            if ("Reparacion".equalsIgnoreCase(p.getEstado())) list.add(p);
        }
        return list.toArray(Producto[]::new);
    }


    @Override
    public Iterator createIterator(String tipo) {
        return new BodegaIterator(this, tipo);
    }

   
    public List<Producto> getProductosSnapshot() {
        return new ArrayList<>(productos);
    }

    public void addProducto(Producto p) {
        if (p != null) productos.add(p);
    }

    public void removeProducto(Producto p) {
        productos.remove(p);
    }
}
