package listaEnlazada;

public class pila<T> {
    
    private Nodo<T> cima;   //Refenrecia al nodo en la cima
    private int tamanio;    //Contador de elementos en la pila
    
    public pila() {
        this.cima = null;
        this.tamanio = 0;
    }
    
    // Insertar un elemento en primer lugar
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.enlace = cima;
        cima = nuevo;
        tamanio ++;
    }
    
    // Quitar y devolver el elemento en la cima
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía");
        }
        T dato = cima.dato;
        cima = cima.enlace;
        tamanio --;
        return dato;
    }
    
    private boolean isEmpty(){
        return (cima == null);
    }
    
    private int size(){
        return tamanio;
    }
}
