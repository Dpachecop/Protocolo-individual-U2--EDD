/**
 * Clase auxiliar para almacenar pedidos que no pudieron ser procesados
 * por falta de stock. Se usará en la QueueManual de "pedidos pendientes".
 */
public class Pedido {
    private final String nombreProducto;
    private final int cantidadSolicitada;

    public Pedido(String nombreProducto, int cantidadSolicitada) {
        this.nombreProducto = nombreProducto;
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    @Override
    public String toString() {
        return String.format("Pedido[Producto: %s, Cantidad: %d]", 
            nombreProducto, cantidadSolicitada);
    }
}   