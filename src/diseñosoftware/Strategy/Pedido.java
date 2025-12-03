package diseñosoftware.Strategy;

import java.util.LinkedList;

public class Pedido {

    private LinkedList<Articulo> articulos;
    private Ubicacion ubicacion;

    public Pedido() {
        this.articulos = new LinkedList<>();
        this.ubicacion = null;
    }

    public LinkedList<Articulo> getArticulos() {
        return articulos;
    }

    public void setArticulos(LinkedList<Articulo> articulos) {
        this.articulos = articulos;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

}
