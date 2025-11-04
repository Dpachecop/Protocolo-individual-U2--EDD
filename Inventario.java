import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import diseño_codigo.EmptyStackException;
import diseño_codigo.QueueManual;
import diseño_codigo.StackManual;

public class Inventario {

    private List<Producto> productos;
    
    // --- NUEVO (Parte A.2): Integración Pila y Cola ---
    // Pila para el historial de "Deshacer" (Undo)
    private StackManual<OperacionInventario> historialOperaciones;
    
    // Cola para Pedidos Pendientes (Backorders)
    private QueueManual<Pedido> pedidosPendientes;
    // ----------------------------------------------------


    public Inventario() {
        this.productos = new ArrayList<>();
        // NUEVO: Inicializar las estructuras
        this.historialOperaciones = new StackManual<>();
        this.pedidosPendientes = new QueueManual<>();
    }

    // --- MÉTODOS DE GESTIÓN DE PRODUCTOS (MODIFICADO) ---
    public void agregarProducto(Producto producto) {
        if (buscarProducto(producto.getNombre()).isEmpty()) {
            this.productos.add(producto);
            Collections.sort(this.productos);
            System.out.println("Producto '" + producto.getNombre() + "' agregado al inventario.");
            
            // NUEVO: Al agregar un producto, intentamos procesar pedidos pendientes
            procesarPedidosPendientes();
        } else {
            System.out.println("Error: El producto '" + producto.getNombre() + "' ya existe.");
        }
    }

    // --- BÚSQUEDA (Sin cambios) ---
    public Optional<Producto> buscarProducto(String nombre) {
        int index = Collections.binarySearch(productos, new Producto(nombre, 0));
        if (index < 0) {
            return Optional.empty();
        } else {
            return Optional.of(productos.get(index));
        }
    }

    // --- ORDENAMIENTO (Sin cambios) ---
    public void ordenarPorNombreBurbuja() {
        // ... (código igual)
        int n = productos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (productos.get(j).getNombre().compareTo(productos.get(j + 1).getNombre()) > 0) {
                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
        System.out.println("\nInventario ordenado manualmente (Burbuja).");
    }

    public void ordenarPorNombreNativo() {
        // ... (código igual)
        Collections.sort(productos);
        System.out.println("\nInventario ordenado con herramienta nativa (Collections.sort).");
    }


    // --- MÉTODOS PARA REGISTRAR MOVIMIENTOS (MODIFICADOS) ---
    
    public void registrarEntrada(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProducto(nombreProducto);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            producto.registrarEntrada(cantidad);
            System.out.println("Entrada registrada para '" + nombreProducto + "'.");
            
            // NUEVO (Pila Undo): Guardamos la operación para poder deshacerla
            historialOperaciones.push(new OperacionInventario("entrada", producto, cantidad));
            
            // NUEVO (Cola Pedidos): Intentamos procesar pedidos pendientes de ESTE producto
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
        
        // MODIFICADO: Verificamos si podemos registrar la salida
        if (producto.getStockActual() >= cantidad) {
            // Caso 1: Hay stock suficiente
            producto.registrarSalida(cantidad);
            System.out.println("Salida registrada para '" + nombreProducto + "'.");
            
            // NUEVO (Pila Undo): Guardamos la operación
            historialOperaciones.push(new OperacionInventario("salida", producto, cantidad));
            
        } else {
            // Caso 2: No hay stock suficiente
            System.out.println("Error: Stock insuficiente para '" + nombreProducto + "'.");
            
            // NUEVO (Cola Pedidos): Encolamos el pedido pendiente
            Pedido pedido = new Pedido(nombreProducto, cantidad);
            pedidosPendientes.enqueue(pedido);
            System.out.println("-> Pedido de " + cantidad + "x '" + nombreProducto + "' ha sido encolado (pendiente).");
        }
    }

    // --- NUEVOS MÉTODOS (Parte A.2) ---

    /**
     * (PILA) Deshace la última operación (entrada o salida) registrada.
     */
    public void deshacerUltimaOperacion() {
        System.out.println("\n--- Intentando Deshacer (Undo) ---");
        try {
            OperacionInventario ultimaOp = historialOperaciones.pop();
            System.out.println("Deshaciendo operación: " + ultimaOp);
            ultimaOp.revertir();
            System.out.println("¡Operación revertida exitosamente!");
        } catch (EmptyStackException e) {
            System.out.println("Error: No hay operaciones para deshacer.");
        }
    }

    /**
     * (COLA) Procesa los pedidos pendientes si hay stock disponible.
     */
    public void procesarPedidosPendientes() {
        if (pedidosPendientes.isEmpty()) {
            // No hacer nada si la cola está vacía
            return;
        }
        
        System.out.println("\n--- Revisando Pedidos Pendientes ---");
        int n = pedidosPendientes.size();
        boolean procesado = false;
        
        // Revisamos toda la cola (damos una vuelta)
        for(int i = 0; i < n; i++) {
            Pedido pedido = pedidosPendientes.dequeue();
            Optional<Producto> productoOpt = buscarProducto(pedido.getNombreProducto());

            if (productoOpt.isPresent() && productoOpt.get().getStockActual() >= pedido.getCantidadSolicitada()) {
                // Hay stock, procesamos el pedido (es una salida)
                System.out.println("¡Procesando pedido pendiente!: " + pedido);
                registrarSalida(pedido.getNombreProducto(), pedido.getCantidadSolicitada());
                procesado = true;
            } else {
                // No hay stock (o el producto ya no existe), lo volvemos a encolar
                pedidosPendientes.enqueue(pedido);
            }
        }
        
        if (!procesado) {
            System.out.println("No hay stock suficiente para procesar los pedidos pendientes.");
        }
    }


    // --- MÉTODOS DE REPORTE (MODIFICADOS) ---
    public void generarReporteExistencias() {
        System.out.println("\n--- REPORTE DE EXISTENCIAS ---");
        // ... (código igual)
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("------------------------------------");
        System.out.printf("%-20s | %s\n", "Producto", "Stock Actual");
        System.out.println("------------------------------------");
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("------------------------------------\n");
    }
    
    // NUEVO: Reporte de pedidos pendientes
    public void generarReportePedidosPendientes() {
        System.out.println("\n--- REPORTE DE PEDIDOS PENDIENTES (COLA) ---");
        if (pedidosPendientes.isEmpty()) {
            System.out.println("No hay pedidos pendientes.");
        } else {
            System.out.println(pedidosPendientes);
        }
        System.out.println("------------------------------------\n");
    }

    public void generarReporteMovimientos() {
        // ... (código igual)
        System.out.println("\n--- REPORTE DE MOVIMIENTOS ---");
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        for (Producto p : productos) {
            System.out.println("\n--- Historial de: " + p.getNombre() + " ---");
            if (p.getHistorialMovimientos().isEmpty()) {
                System.out.println("Sin movimientos registrados.");
            } else {
                for (String registro : p.getHistorialMovimientos()) {
                    System.out.println("  - " + registro);
                }
            }
        }
        System.out.println("\n--- FIN DEL REPORTE ---\n");
    }
}