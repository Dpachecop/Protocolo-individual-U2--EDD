import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Inventario miInventario = new Inventario();

        System.out.println("--- Cargando productos iniciales ---");
        miInventario.agregarProducto(new Producto("Teclado Mecánico", 25)); // Stock Medio
        miInventario.agregarProducto(new Producto("Laptop Gamer", 10));     // Stock Bajo
        miInventario.agregarProducto(new Producto("Mouse Inalámbrico", 50)); // Stock Alto
        miInventario.agregarProducto(new Producto("Monitor Curvo", 15));     // Stock Bajo
        miInventario.agregarProducto(new Producto("Silla Gamer", 30));     // Stock Medio
        System.out.println();

        System.out.println("--- Estado Inicial del Inventario (Ordenado por TreeMap) ---");
        miInventario.generarReporteExistencias();

        System.out.println("\n--- Realizando operaciones de inventario ---");
        miInventario.registrarEntrada("Laptop Gamer", 5); // Stock será 15 (Bajo)
        miInventario.registrarSalida("Mouse Inalámbrico", 10); // Stock será 40 (Medio)
        miInventario.registrarSalida("Teclado Mecánico", 30); // Error
        miInventario.registrarSalida("Webcam HD", 5); // Error
        System.out.println();

        System.out.println("\n--- Estado Final del Inventario ---");
        // Stocks finales:
        // Laptop Gamer: 15
        // Monitor Curvo: 15
        // Teclado Mecánico: 25
        // Silla Gamer: 30
        // Mouse Inalámbrico: 40
        miInventario.generarReporteExistencias();


        // --- PRUEBAS DE OPERACIONES DE LA PARTE B ---
        System.out.println("\n--- INICIO PRUEBAS PARTE B ---");

        // 1. Transformación (map)
        List<String> nombres = miInventario.obtenerNombresDeProductos();
        System.out.println(nombres);

        // 2. Filtrado (filter)
        List<Producto> stockBajo = miInventario.obtenerProductosConStockBajo(20);
        stockBajo.forEach(p -> System.out.println("  - " + p));

        // 4. Conjuntos (Set operations)
        Inventario inventarioSecundario = new Inventario();
        inventarioSecundario.agregarProducto(new Producto("Laptop Gamer", 100));
        inventarioSecundario.agregarProducto(new Producto("Silla Gamer", 50));
        inventarioSecundario.agregarProducto(new Producto("Impresora 3D", 5));
        Set<String> comunes = miInventario.obtenerProductosEnComun(inventarioSecundario);
        System.out.println("Productos en común: " + comunes);

        // 5. Mapas (groupingBy)
        Map<String, List<Producto>> grupos = miInventario.agruparProductosPorStock();
        grupos.forEach((rango, lista) -> {
            System.out.println("  Grupo: " + rango);
            lista.forEach(p -> System.out.println("    -> " + p.getNombre()));
        });
        System.out.println("--- FIN PRUEBAS PARTE B ---");


        // --- PRUEBAS DE INTEGRACIÓN PARTE F ---
        System.out.println("\n--- INICIO PRUEBAS PARTE F ---");

        // 3. Top-N con Map + sort
        // Pedimos el Top 3 de productos con más stock
        miInventario.generarReporteTopNStock(3);

        // 4. Pipeline declarativo
        List<String> reportePipeline = miInventario.obtenerReportePipelineCompleto();
        System.out.println("  Resultado: " + reportePipeline);

        System.out.println("--- FIN PRUEBAS PARTE F ---");


        // Reporte final de movimientos
        miInventario.generarReporteMovimientos();
    }
}