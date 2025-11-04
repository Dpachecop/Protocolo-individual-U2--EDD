package diseño_codigo;
/**
 * Nodo genérico para la implementación de la Cola (QueueManual).
 * Almacena un valor y una referencia al nodo "siguiente" (el que está detrás).
 */
class QueueNode<T> {
    T value;
    QueueNode<T> next; // Referencia al siguiente en la fila

    public QueueNode(T value) {
        this.value = value;
        this.next = null;
    }
}