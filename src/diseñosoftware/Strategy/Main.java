package diseñosoftware.Strategy;

public class Main {
    public static void main(String[] args) {
        
        Logistica logistica = new Logistica();
        Pedido pedido = new Pedido();
        Ubicacion ubicacion = new Ubicacion();

        // Logica de pedido
        pedido.setUbicacion(ubicacion);

        // Agregar articulos al pedido
        //pedido.getArticulos().add();

        // Configurar la via de distribucion
        logistica.setViaDistribucion(new ViaAerea());

        // Distribuir cada articulo del pedido
        for(Articulo articulo : pedido.getArticulos()){
            logistica.distribuirArticulo(articulo, pedido.getUbicacion());
        }

    }
    
}