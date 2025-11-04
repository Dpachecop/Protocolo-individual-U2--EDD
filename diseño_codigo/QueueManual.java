package diseño_codigo;
/**
 * Implementación de una Cola (Queue) genérica FIFO usando nodos enlazados.
 * Cumple con los requisitos de la Parte A de la actividad.
 */
public class QueueManual<T> {

    // Punteros al inicio (front) y al final (back/tail)
    private QueueNode<T> front;
    private QueueNode<T> back;
    private int size;

    /**
     * Constructor: Inicializa una cola vacía.
     * Precondición: N/A
     * Postcondición: La cola se crea vacía (front y back son null).
     */
    public QueueManual() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

    /**
     * Añade un elemento al final de la cola (FIFO).
     * Complejidad: O(1)
     * @param value El valor a encolar.
     */
    public void enqueue(T value) {
        QueueNode<T> newNode = new QueueNode<>(value);
        
        if (isEmpty()) {
            // Si está vacía, el nuevo nodo es tanto el frente como el final
            this.front = newNode;
            this.back = newNode;
        } else {
            // Si no, el 'back' actual apunta al nuevo nodo
            this.back.next = newNode;
            // El nuevo nodo se convierte en el 'back'
            this.back = newNode;
        }
        this.size++;
    }

    /**
     * Remueve y retorna el elemento al inicio de la cola.
     * Complejidad: O(1)
     * @return El valor que estaba al frente.
     * @throws EmptyQueueException si la cola está vacía.
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        // Guarda el valor del 'front'
        T value = this.front.value;
        // El 'front' avanza al siguiente en la fila
        this.front = this.front.next;
        
        // Si 'front' se vuelve null, la cola quedó vacía
        // y debemos actualizar 'back' también.
        if (this.front == null) {
            this.back = null;
        }
        
        this.size--;
        return value;
    }

    /**
     * Retorna el elemento al inicio de la cola SIN removerlo.
     * Complejidad: O(1)
     * @return El valor que está al frente.
     * @throws EmptyQueueException si la cola está vacía.
     */
    public T front() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return this.front.value;
    }

    /**
     * Verifica si la cola no tiene elementos.
     * @return true si el tamaño es 0.
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Retorna el número de elementos en la cola.
     * @return el campo 'size'.
     */
    public int size() {
        return this.size;
    }

    /**
     * Vacía la cola, eliminando todas las referencias.
     * Postcondición: front y back son null, size es 0.
     */
    public void clear() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }
    
    // Método opcional (Recomendado) para imprimir
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Queue (front -> back): [");
        QueueNode<T> current = this.front;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}