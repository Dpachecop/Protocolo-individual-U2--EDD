package diseño_codigo;
/**
 * Nodo genérico para la implementación de la Pila (StackManual).
 * Almacena un valor y una referencia al nodo "siguiente" (el que está debajo).
 */
class StackNode<T> {
    T value;
    StackNode<T> next; // Referencia al nodo de abajo

    public StackNode(T value, StackNode<T> next) {
        this.value = value;
        this.next = next;
    }
}