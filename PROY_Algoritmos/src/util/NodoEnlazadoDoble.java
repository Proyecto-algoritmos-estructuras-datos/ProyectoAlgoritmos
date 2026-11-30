package util;

import java.util.List;
import modelo.MovimientoInventario;

public class NodoEnlazadoDoble {
    private List<MovimientoInventario> subLista; // Los registros de esta página
    private NodoEnlazadoDoble anterior;
    private NodoEnlazadoDoble siguiente;

    public NodoEnlazadoDoble(List<MovimientoInventario> subLista) {
        this.subLista = subLista;
        this.anterior = null;
        this.siguiente = null;
    }

    public List<MovimientoInventario> getSubLista() { return subLista; }
    public void setSubLista(List<MovimientoInventario> subLista) { this.subLista = subLista; }

    public NodoEnlazadoDoble getAnterior() { return anterior; }
    public void setAnterior(NodoEnlazadoDoble anterior) { this.anterior = anterior; }

    public NodoEnlazadoDoble getSiguiente() { return siguiente; }
    public void setSiguiente(NodoEnlazadoDoble siguiente) { this.siguiente = siguiente; }
}
