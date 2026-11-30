package util;

import java.util.*;
import modelo.Marca;

public class ListaEnlazadaSimple {

    private NodoEnlazadoSimple cabeza;
    private NodoEnlazadoSimple cola;
    private int tamanio;

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public NodoEnlazadoSimple getCabeza() {
        return cabeza;
    }

    // INSERCIÓN: siempre al final
    public void agregarAlFinal(Marca marca) {
        NodoEnlazadoSimple nuevo = new NodoEnlazadoSimple(marca);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            cola.setSiguiente(nuevo);
        }
        cola = nuevo;
        tamanio++;
    }

    // BÚSQUEDXA por ID: devuelve el NODO (el formulario lo necesita para poder seguir avanzando)
    public NodoEnlazadoSimple buscarNodoPorId(int id) {
        NodoEnlazadoSimple actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getIdMarca() == id) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    // BÚSQUEDA por nombre (sin distinguir mayúsculas/minúsculas)
    public NodoEnlazadoSimple buscarNodoPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        String buscado = nombre.trim();
        NodoEnlazadoSimple actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getNombreMarca().trim().equalsIgnoreCase(buscado)) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    // ACTUALIZACIÓN: cambia los datos del nodo que tiene ese ID
    public boolean actualizar(Marca marcaNueva) {
        NodoEnlazadoSimple nodo = buscarNodoPorId(marcaNueva.getIdMarca());
        if (nodo == null) {
            return false;
        }
        nodo.setDato(marcaNueva);
        return true;
    }

    public boolean eliminarPorId(int id) {
        NodoEnlazadoSimple anterior = null;
        NodoEnlazadoSimple actual = cabeza;
        while (actual != null && actual.getDato().getIdMarca() != id) {
            anterior = actual;
            actual = actual.getSiguiente();
        }
        if (actual == null) {
            return false; // no hay un nodo con ese ID
        }
        if (anterior == null) {
            cabeza = actual.getSiguiente(); // era la cabeza: la cabeza pasa al siguiente
        } else {
            anterior.setSiguiente(actual.getSiguiente()); // el anterior salta al siguiente
        }
        if (actual == cola) {
            cola = anterior; // era el último: la cola retrocede un nodo
        }
        actual.setSiguiente(null); // el nodo eliminado queda desconectado
        tamanio--;
        return true;
    }

    public void vaciar() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

}
