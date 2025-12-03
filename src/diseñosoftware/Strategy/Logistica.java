package diseñosoftware.Strategy;

public class Logistica {
    private ViaDistribucion viaDistribucion;

    public void setViaDistribucion(ViaDistribucion viaDistribucion){
        this.viaDistribucion = viaDistribucion; 
    }

    public void distribuirArticulo(Articulo a, Ubicacion u){
        viaDistribucion.ejecutarEntrega(a, u);
    }

}
