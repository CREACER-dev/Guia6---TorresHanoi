package PilaListaEnlazada;

public class Nodo<T> {
    
    T dato;
    Nodo<T> referencia;
    
    public Nodo(T dato) {
        this.dato = dato;
        this.referencia = null;
    }
}
