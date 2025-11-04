import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Deque; // Interfaz para Pila (Stack) Y Cola (Queue)
import java.util.ArrayDeque; // Implementación para ambas
import java.util.NoSuchElementException; // Excepción nativa

public class Inventario {

    private List<Producto> productos;
    
    // --- MODIFICADO (Parte B): Integración Pila y Cola Nativas ---
    
    private Deque<OperacionInventario> historialOperaciones;
    
    // CORRECCIÓN: Cambiado de Queue<Pedido> a Deque<Pedido>
    private Deque<Pedido> pedidosPendientes;
    // ----------------------------------------------------


    public Inventario() {
        this.productos = new ArrayList<>();
        this.historialOperaciones = new ArrayDeque<>();
        this.pedidosPendientes = new ArrayDeque<>(); // La inicialización sigue igual
    }

    // --- MÉTODOS DE GESTIÓN DE PRODUCTOS ---
    public void agregarProducto(Producto producto) {
        if (buscarProducto(producto.getNombre()).isEmpty()) {
            this.productos.add(producto);
            Collections.sort(this.productos);
            System.out.println("Producto '" + producto.getNombre() + "' agregado al inventario.");
            procesarPedidosPendientes(); 
        } else {
            System.out.println("Error: El producto '" + producto.getNombre() + "' ya existe.");
        }
    }

    // --- BÚSQUEDA Y ORDENAMIENTO (Sin cambios) ---
    public Optional<Producto> buscarProducto(String nombre) {
        int index = Collections.binarySearch(productos, new Producto(nombre, 0));
        if (index < 0) { return Optional.empty(); }
        else { return Optional.of(productos.get(index)); }
    }
    public void ordenarPorNombreBurbuja() { /* ... (código igual) ... */ }
    public void ordenarPorNombreNativo() { /* ... (código igual) ... */ }


    // --- MÉTODOS PARA REGISTRAR MOVIMIENTOS ---
    
    public void registrarEntrada(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProducto(nombreProducto);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            producto.registrarEntrada(cantidad);
            System.out.println("Entrada registrada para '" + nombreProducto + "'.");
            
            // Pila Nativa: push -> addLast
            historialOperaciones.addLast(new OperacionInventario("entrada", producto, cantidad));
            
            procesarPedidosPendientes(); 
            
        } else {
            System.out.println("Error: No se encontró el producto '" + nombreProducto + "'.");
        }
    }

    public void registrarSalida(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProducto(nombreProducto);
        
        if (productoOpt.isEmpty()) {
             System.out.println("Error: No se encontró el producto '" + nombreProducto + "'.");
             return;
        }

        Producto producto = productoOpt.get();
        
        if (producto.getStockActual() >= cantidad) {
            producto.registrarSalida(cantidad);
            System.out.println("Salida registrada para '" + nombreProducto + "'.");
            
            // Pila Nativa: push -> addLast
            historialOperaciones.addLast(new OperacionInventario("salida", producto, cantidad));
            
        } else {
            System.out.println("Error: Stock insuficiente para '" + nombreProducto + "'.");
            
            // Cola Nativa: enqueue -> addLast
            Pedido pedido = new Pedido(nombreProducto, cantidad);
            pedidosPendientes.addLast(pedido); // Ahora sí funciona
            System.out.println("-> Pedido de " + cantidad + "x '" + nombreProducto + "' ha sido encolado (pendiente).");
        }
    }

    // --- MÉTODOS DE INTEGRACIÓN ---

    /**
     * (PILA Nativa) Deshace la última operación.
     */
    public void deshacerUltimaOperacion() {
        System.out.println("\n--- Intentando Deshacer (Undo) ---");
        try {
            // pop -> removeLast
            OperacionInventario ultimaOp = historialOperaciones.removeLast(); 
            System.out.println("Deshaciendo operación: " + ultimaOp);
            ultimaOp.revertir();
            System.out.println("¡Operación revertida exitosamente!");
        } catch (NoSuchElementException e) { 
            System.out.println("Error: No hay operaciones para deshacer.");
        }
    }

    /**
     * (COLA Nativa) Procesa los pedidos pendientes.
     */
    public void procesarPedidosPendientes() {
        if (pedidosPendientes.isEmpty()) {
            return;
        }
        
        System.out.println("\n--- Revisando Pedidos Pendientes ---");
        int n = pedidosPendientes.size();
        boolean procesado = false;
        
        for(int i = 0; i < n; i++) {
            // dequeue -> removeFirst
            Pedido pedido = pedidosPendientes.removeFirst(); // Ahora sí funciona
            Optional<Producto> productoOpt = buscarProducto(pedido.getNombreProducto());

            if (productoOpt.isPresent() && productoOpt.get().getStockActual() >= pedido.getCantidadSolicitada()) {
                System.out.println("¡Procesando pedido pendiente!: " + pedido);
                registrarSalida(pedido.getNombreProducto(), pedido.getCantidadSolicitada());
                procesado = true;
            } else {
                // enqueue -> addLast
                pedidosPendientes.addLast(pedido); // Ahora sí funciona
            }
        }
        
        if (!procesado) {
            System.out.println("No hay stock suficiente para procesar los pedidos pendientes.");
        }
    }


    // --- MÉTODOS DE REPORTE (Sin cambios) ---
    
    public void generarReporteExistencias() { /* ... (código igual) ... */ }
    
    public void generarReportePedidosPendientes() {
        System.out.println("\n--- REPORTE DE PEDIDOS PENDIENTES (COLA) ---");
        if (pedidosPendientes.isEmpty()) {
            System.out.println("No hay pedidos pendientes.");
        } else {
            System.out.println(pedidosPendientes); 
        }
        System.out.println("------------------------------------\n");
    }

    public void generarReporteMovimientos() { /* ... (código igual) ... */ }
}