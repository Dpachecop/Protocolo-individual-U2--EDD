import java.util.*;
import java.util.stream.Collectors;

public class Inventario {

    // --- REFACTORIZACIÓN PRINCIPAL (CUMPLE PARTE B - Op #6 y #3) ---
    // Se reemplaza List<Producto> por un Map<String, Producto>.
    // La clave (String) es el nombre del producto.
    // Se usa TreeMap para cumplir dos requisitos a la vez:
    // 1. BÚSQUEDA INDEXADA (Op #6): Búsqueda por clave en O(log N).
    // 2. ORDENACIÓN (Op #3): TreeMap mantiene el mapa ordenado por clave (nombre).
    private Map<String, Producto> productos;

    public Inventario() {
        // Inicializamos como TreeMap para asegurar el orden y la eficiencia.
        this.productos = new TreeMap<>();
    }

    // --- MÉTODOS DE GESTIÓN (Refactorizados con Map) ---

    public void agregarProducto(Producto producto) {
        // .putIfAbsent() es la forma eficiente y atómica de insertar si no existe.
        // Si .putIfAbsent() devuelve null, significa que se agregó con éxito.
        if (this.productos.putIfAbsent(producto.getNombre(), producto) == null) {
            System.out.println("Producto '" + producto.getNombre() + "' agregado al inventario.");
        } else {
            System.out.println("Error: El producto '" + producto.getNombre() + "' ya existe.");
        }
    }

    // BÚSQUEDA (Op #6) 
    // Ahora es mucho más simple y eficiente gracias al Map.
    public Optional<Producto> buscarProducto(String nombre) {
        // .get() en un Map es O(log N) para TreeMap.
        // Optional.ofNullable maneja el caso de que .get() devuelva null.
        return Optional.ofNullable(this.productos.get(nombre));
    }


    // --- MÉTODOS DE ORDENAMIENTO (Op #3) ---
    // Los métodos ordenarPorNombreBurbuja() y ordenarPorNombreNativo()
    // se han ELIMINADO. Ya no son necesarios.
    // El TreeMap mantiene la colección ordenada automáticamente.

    // --- MOVIMIENTOS (Usando la nueva búsqueda) ---

    public void registrarEntrada(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProducto(nombreProducto);
        if (productoOpt.isPresent()) {
            productoOpt.get().registrarEntrada(cantidad);
            System.out.println("Entrada registrada para '" + nombreProducto + "'.");
        } else {
            System.out.println("Error: No se encontró el producto '" + nombreProducto + "'.");
        }
    }

    public void registrarSalida(String nombreProducto, int cantidad) {
        Optional<Producto> productoOpt = buscarProducto(nombreProducto);
        if (productoOpt.isPresent()) {
            if (!productoOpt.get().registrarSalida(cantidad)) {
                System.out.println("Error: Stock insuficiente para '" + nombreProducto + "'.");
            } else {
                System.out.println("Salida registrada para '" + nombreProducto + "'.");
            }
        } else {
            System.out.println("Error: No se encontró el producto '" + nombreProducto + "'.");
        }
    }

    // --- REPORTES (Refactorizados con Map) ---

    public void generarReporteExistencias() {
        System.out.println("\n--- REPORTE DE EXISTENCIAS (Ordenado por TreeMap) ---");
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("------------------------------------");
        System.out.printf("%-20s | %s\n", "Producto", "Stock Actual");
        System.out.println("------------------------------------");
        // Simplemente iteramos sobre los valores del Map.
        // Vendrán ordenados por la clave (nombre) gracias a TreeMap.
        for (Producto p : this.productos.values()) {
            System.out.println(p); // Llama a toString()
        }
        System.out.println("------------------------------------\n");
    }

    public void generarReporteMovimientos() {
        System.out.println("\n--- REPORTE DE MOVIMIENTOS ---");
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        // Igualmente, .values() nos da los productos en orden.
        for (Producto p : this.productos.values()) {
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

    // --- NUEVOS MÉTODOS - PARTE B: OPERACIONES OBLIGATORIAS ---

    /**
     * PARTE B - Op #1: TRANSFORMACIÓN (map) 
     * Transforma la colección de Productos a una lista de sus nombres (List<String>).
     */
    public List<String> obtenerNombresDeProductos() {
        System.out.println("\n--- Op. Transformación (map): Nombres de Productos ---");
        return this.productos.values().stream() // 1. Obtiene la colección de Productos
                .map(Producto::getNombre)         // 2. Transforma cada Producto a su String (nombre)
                .collect(Collectors.toList());    // 3. Recolecta el resultado en una nueva Lista
    }

    /**
     * PARTE B - Op #2: FILTRADO (filter) 
     * Devuelve una subcolección de productos cuyo stock es menor a un límite.
     */
    public List<Producto> obtenerProductosConStockBajo(int limiteStock) {
        System.out.println("\n--- Op. Filtrado (filter): Productos con stock < " + limiteStock + " ---");
        return this.productos.values().stream() // 1. Obtiene la colección
                .filter(p -> p.getStockActual() < limiteStock) // 2. Filtra (se queda solo con los que cumplen)
                .collect(Collectors.toList());   // 3. Recolecta en una nueva Lista
    }


    /**
     * PARTE B - Op #4: CONJUNTOS (Set operations) 
     * Demuestra una operación de Intersección.
     * Devuelve un Set de nombres de productos que existen en ESTE inventario
     * Y TAMBIÉN en otro inventario.
     */
    public Set<String> obtenerProductosEnComun(Inventario otroInventario) {
        System.out.println("\n--- Op. Conjuntos (Set): Intersección de Inventarios ---");
        // 1. Obtenemos el Set de claves (nombres) de este inventario. O(1)
        Set<String> nombresEsteInventario = new HashSet<>(this.productos.keySet());

        // 2. Obtenemos el Set de claves (nombres) del otro inventario. O(N)
        Set<String> nombresOtroInventario = otroInventario.productos.keySet();

        // 3. .retainAll() calcula la INTERSECCIÓN. Modifica el set original.
        // Solo deja los elementos que también están en 'nombresOtroInventario'.
        nombresEsteInventario.retainAll(nombresOtroInventario);

        return nombresEsteInventario;
    }

    /**
     * PARTE B - Op #5: MAPAS (conteo y agrupación) 
     * Agrupa los productos por un criterio (ej. "Stock Bajo", "Stock Medio", "Stock Alto").
     * Devuelve un Map donde la clave es el grupo (String) y el valor es la lista
     * de productos en ese grupo.
     */
    public Map<String, List<Producto>> agruparProductosPorStock() {
        System.out.println("\n--- Op. Mapas (groupingBy): Agrupación por Rango de Stock ---");
        return this.productos.values().stream()
                .collect(Collectors.groupingBy(p -> {
                    // Lógica de agrupación
                    if (p.getStockActual() < 20) {
                        return "Stock Bajo (< 20)";
                    } else if (p.getStockActual() < 50) {
                        return "Stock Medio (20-49)";
                    } else {
                        return "Stock Alto (>= 50)";
                    }
                }));
    }

    // --- NUEVOS MÉTODOS - PARTE F: INTEGRACIÓN MÍNIMA ---

    /**
     * PARTE F - Op #3: Top-N con Map + sort
     * Genera un reporte de los N productos con mayor stock, ordenados de mayor a menor.
     */
    public void generarReporteTopNStock(int n) {
        System.out.println("\n--- PARTE F: Reporte Top " + n + " Productos con Mayor Stock ---");
        
        // El Map (productos.values()) no está ordenado por stock.
        // Usamos Streams para ordenarlo.
        List<Producto> topN = this.productos.values().stream()
                // Ordenamos usando un Comparator.
                // Comparator.comparingInt() es la forma moderna.
                // .reversed() invierte el orden (de mayor a menor).
                .sorted(Comparator.comparingInt(Producto::getStockActual).reversed())
                // .limit(n) corta el stream después de N elementos.
                .limit(n)
                // Recolectamos el resultado.
                .collect(Collectors.toList());

        int ranking = 1;
        for (Producto p : topN) {
            System.out.printf("  #%d: %-20s (Stock: %d)\n", ranking++, p.getNombre(), p.getStockActual());
        }
    }

    /**
     * PARTE F - Op #4: Pipeline declarativo (map -> filter -> sort)
     * Genera una lista de nombres de productos (map) que tienen
     * stock "medio" (filter), ordenados alfabéticamente (sort).
     */
    public List<String> obtenerReportePipelineCompleto() {
        System.out.println("\n--- PARTE F: Pipeline Declarativo (map -> filter -> sort) ---");
        System.out.println("Buscando productos con stock 'Medio' (20-49), devolviendo sus nombres ordenados:");

        return this.productos.values().stream()
                // 1. FILTRADO (filter)
                .filter(p -> p.getStockActual() >= 20 && p.getStockActual() < 50)
                // 2. TRANSFORMACIÓN (map)
                .map(Producto::getNombre)
                // 3. ORDENACIÓN (sort)
                .sorted() // Usa el orden natural de String (alfabético)
                // 4. RECOLECCIÓN (collect)
                .collect(Collectors.toList());
    }
}