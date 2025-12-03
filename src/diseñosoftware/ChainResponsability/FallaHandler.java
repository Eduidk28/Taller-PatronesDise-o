/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class FallaHandler extends BaseHandler {
    @Override
    public void handle(CambioRequest request) {
        if (!request.tipoFallo.equals("cubierto")) { // Simulación de validación
            System.out.println("Fallo NO cubierto por garantia");
            return;
        }
        System.out.println("Fallo cubierto por garantia");
        handleNext(request);
    }
}