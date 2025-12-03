package diseñosoftware.Strategy;

public class Ubicacion {
    private String altitud;
    private String latitud;

    public Ubicacion() {
        this.altitud = "";
        this.latitud = "";
    }

    public String getAltitud() {
        return altitud;
    }

    public void setAltitud(String altitud) {
        this.altitud = altitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }
}
