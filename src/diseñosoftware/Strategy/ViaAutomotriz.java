package diseñosoftware.Strategy;

public class ViaAutomotriz implements ViaDistribucion{

    @Override
    public boolean ejecutarEntrega(Articulo a, Ubicacion u) {
        // Lógica de distribución
        return true;
    }

    @Override
    public boolean calcularCosto(Articulo a, Ubicacion u) {
        // Lógica de calculo de costo
        return true;
    }

    @Override
    public boolean calcularTiempo(Articulo a, Ubicacion u) {
        // Lógica de calculo de tiempo
        return true;
    }
    
}
