package PilaEnlazada;

public class Pila<T> {

    private Nodo<T> primero;
    private int tamanio;

    public Pila() {
        primero = null;
        tamanio = 0;
    }
    
    public Pila(Pila pila){
        Pila<T> temp = new Pila<>();
        
        while(!pila.isEmpty()) {
            temp.push((T) pila.pop());
        }
        
        while(!temp.isEmpty()) {
            T dato = temp.pop();
            pila.push(dato);
            this.push((T) dato);
        }
    }

    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.referencia = primero;
        primero = nuevo;
        tamanio++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía.");
        }
        T dato = primero.dato;
        primero = primero.referencia;
        tamanio--;
        return dato;
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Underflow: La pila está vacía.");
        }
        return primero.dato;
    }

    public boolean isEmpty() {
        return (primero == null);
    }

    public int size() {
        return tamanio;
    }
}
