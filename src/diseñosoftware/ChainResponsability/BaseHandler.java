/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diseñosoftware.ChainResponsability;

/**
 *
 * @author HP
 */
public abstract class BaseHandler implements Handler {
    protected Handler next;

    @Override
    public void setNext(Handler handler) {
        this.next = handler;
    }

    protected void handleNext(CambioRequest request) {
        if (next != null) {
            next.handle(request);
        }
    }
}
