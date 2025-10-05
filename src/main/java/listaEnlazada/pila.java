package listaEnlazada;

public class Pila<T> {
    
    private Nodo<T> cima;   // Es una referencia del primer nodo
    private int tamanio;    // Es el tamaño de la pila
    
    public Pila() {
        this.cima = null;
        this.tamanio = 0;
    }
    
    public void push(T dato){
        Nodo<T> temp = new Nodo<>(dato);
        temp.referencia = cima;
        cima = temp;
        tamanio ++;
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía.");
        }
        return cima.dato;
    }
    
    public boolean isEmpty() {
        return (cima == null);
    }
    
    public int size(){
        return tamanio;
    }
}
