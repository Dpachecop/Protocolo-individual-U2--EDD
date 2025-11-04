

/**
 * Clase auxiliar para guardar el estado de una operación (entrada o salida)
 * y poder revertirla. Se usará en el StackManual de "deshacer".
 */
public class OperacionInventario {
    
    // Tipo de operación: "entrada" o "salida"
    private final String tipo; 
    private final Producto producto;
    private final int cantidad;

    public OperacionInventario(String tipo, Producto producto, int cantidad) {
        this.tipo = tipo;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    /**
     * Revierte la operación.
     * Si fue una "entrada", ejecuta una "salida".
     * Si fue una "salida", ejecuta una "entrada".
     */
    public void revertir() {
        if ("entrada".equals(tipo)) {
            // Revierte la entrada (hace una salida)
            // Usamos el método interno del producto para no generar un nuevo historial
            producto.registrarSalida(cantidad);
        } else if ("salida".equals(tipo)) {
            // Revierte la salida (hace una entrada)
            producto.registrarEntrada(cantidad);
        }
    }

    @Override
    public String toString() {
        return String.format("Operacion[Tipo: %s, Producto: %s, Cantidad: %d]", 
            tipo, producto.getNombre(), cantidad);
    }
}