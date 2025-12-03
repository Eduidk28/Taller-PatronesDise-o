/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class AprobaciónGerencialHandler extends BaseHandler {
    @Override
    public void handle(CambioRequest request) {
        if (request.precio > 1000) {
            System.out.println("Requiere aprobacion de gerencia... Aprobado");
        } else {
            System.out.println("No requiere aprobacion gerencial");
        }
        handleNext(request);
    }
}
