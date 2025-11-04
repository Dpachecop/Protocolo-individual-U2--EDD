package diseño_codigo;
/**
 * Implementación de una Pila (Stack) genérica LIFO usando nodos enlazados.
 * Cumple con los requisitos de la Parte A de la actividad.
 */
public class StackManual<T> {

    // 'head' (o 'top') apunta al último elemento añadido
    private StackNode<T> head;
    private int size;

    /**
     * Constructor: Inicializa una pila vacía.
     * Precondición: N/A
     * Postcondición: La pila se crea con tamaño 0.
     */
    public StackManual() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Añade un elemento a la cima de la pila (LIFO).
     * Complejidad: O(1)
     * @param value El valor a insertar.
     */
    public void push(T value) {
        // El nuevo nodo apunta al 'head' anterior.
        StackNode<T> newNode = new StackNode<>(value, this.head);
        // El nuevo nodo se convierte en el 'head'.
        this.head = newNode;
        this.size++;
    }

    /**
     * Remueve y retorna el elemento en la cima de la pila.
     * Complejidad: O(1)
     * @return El valor que estaba en la cima.
     * @throws EmptyStackException si la pila está vacía.
     */
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        // Guarda el valor del 'head'
        T value = this.head.value;
        // El 'head' ahora es el nodo que estaba debajo
        this.head = this.head.next;
        this.size--;
        return value;
    }

    /**
     * Retorna el elemento en la cima de la pila SIN removerlo.
     * Complejidad: O(1)
     * @return El valor que está en la cima.
     * @throws EmptyStackException si la pila está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return this.head.value;
    }

    /**
     * Verifica si la pila no tiene elementos.
     * @return true si el tamaño es 0.
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Retorna el número de elementos en la pila.
     * @return el campo 'size'.
     */
    public int size() {
        return this.size;
    }

    /**
     * Vacía la pila, eliminando todas las referencias.
     * Postcondición: head es null y size es 0.
     */
    public void clear() {
        this.head = null;
        this.size = 0;
    }

    // Método opcional (Recomendado) para imprimir
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stack (top -> bottom): [");
        StackNode<T> current = this.head;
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