/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class InventarioHandler extends BaseHandler {
    @Override
    public void handle(CambioRequest request) {
        boolean existeStock = true; // Simulación bodega
        if (!existeStock) {
            System.out.println("No existe stock en bodega");
            return;
        }
        System.out.println("Stock disponible en bodega");
        handleNext(request);
    }
}

