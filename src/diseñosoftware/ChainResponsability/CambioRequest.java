/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class CambioRequest {
    String productoID;
    double precio;
    boolean enGarantia;
    String tipoFallo;


public CambioRequest(String id, double precio, boolean garantia, String fallo) {
        this.productoID = id;
        this.precio = precio;
        this.enGarantia = garantia;
        this.tipoFallo = fallo;
    }
}