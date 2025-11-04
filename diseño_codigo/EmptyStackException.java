package diseño_codigo;
/**
 * Excepción personalizada lanzada por StackManual cuando se intenta
 * aplicar pop() o peek() sobre una pila vacía.
 */
public class EmptyStackException extends RuntimeException {
    public EmptyStackException() {
        super("Error: La pila está vacía.");
    }

    public EmptyStackException(String message) {
        super(message);
    }
}