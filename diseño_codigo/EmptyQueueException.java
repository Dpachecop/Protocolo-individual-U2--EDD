package diseño_codigo;
/**
 * Excepción personalizada lanzada por QueueManual cuando se intenta
 * aplicar dequeue() o front() sobre una cola vacía.
 */
public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Error: La cola está vacía.");
    }

    public EmptyQueueException(String message) {
        super(message);
    }
}