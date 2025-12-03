/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public class Main {
    public static void main(String[] args) {
        Handler h1 = new GarantiaHandler();
        Handler h2 = new FallaHandler();
        Handler h3 = new InventarioHandler();
        Handler h4 = new AprobaciónGerencialHandler();

        // Construcción del chain
        h1.setNext(h2);
        h2.setNext(h3);
        h3.setNext(h4);
        h4.setNext(null); // Fin de la cadena

        // Prueba del chain
        CambioRequest request = new CambioRequest("P-001", 1500, true, "cubierto");
        h1.handle(request);
    }
}
