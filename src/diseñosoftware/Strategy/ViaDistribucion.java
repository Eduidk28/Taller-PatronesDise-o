package diseñosoftware.Strategy;

public interface ViaDistribucion {

    boolean ejecutarEntrega(Articulo a, Ubicacion u);
    boolean calcularCosto(Articulo a, Ubicacion u);
    boolean calcularTiempo(Articulo a, Ubicacion u);

}
