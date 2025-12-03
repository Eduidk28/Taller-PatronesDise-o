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
public class BodegaIterator implements Iterator {
    private final Bodega bodega;
    private final String tipo;
    private final List<Producto> productos;
    private int position = 0;

    public BodegaIterator(Bodega bodega, String tipo) {
        this.bodega = bodega;
        this.tipo = tipo;
        this.productos = buildSnapshot();
    }

    private List<Producto> buildSnapshot() {
        List<Producto> raw = bodega.getProductosSnapshot();
        List<Producto> filtered = new ArrayList<>();
        for (Producto p : raw) {
            if (p.getEstado() != null && p.getEstado().equalsIgnoreCase(tipo)) {
                filtered.add(p);
            }
        }
        return filtered;
    }

    @Override
    public boolean hasNext() {
        return position < productos.size();
    }

    @Override
    public Producto getNext() {
        if (!hasNext()) throw new IllegalStateException("No more elements");
        return productos.get(position++);
    }
}
