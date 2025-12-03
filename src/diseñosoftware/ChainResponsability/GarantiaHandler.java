/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class GarantiaHandler extends BaseHandler {
    @Override
    public void handle(CambioRequest request) {
        if (!request.enGarantia) {
            System.out.println("Producto fuera de garantia");
            return;
        }
        System.out.println("En periodo de garantia");
        handleNext(request);
    }
}
