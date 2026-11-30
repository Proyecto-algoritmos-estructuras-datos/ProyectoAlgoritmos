
package util;

import modelo.Marca;



public class NodoEnlazadoSimple {

    private Marca dato;
    private NodoEnlazadoSimple siguiente;
 
    public NodoEnlazadoSimple(Marca dato) {
        this.dato = dato;
        this.siguiente = null;
    }
 
    // GETTERS - SETTERS
    public Marca getDato() {
        return dato;
    }
 
    public void setDato(Marca dato) {
        this.dato = dato;
    }
 
    public NodoEnlazadoSimple getSiguiente() {
        return siguiente;
    }
 
    public void setSiguiente(NodoEnlazadoSimple siguiente) {
        this.siguiente = siguiente;
    }
    
}