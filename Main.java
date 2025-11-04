import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Inventario miInventario = new Inventario();

        System.out.println("--- Cargando productos iniciales ---");
        // El orden de inserción no importa, TreeMap los ordenará
        miInventario.agregarProducto(new Producto("Teclado Mecánico", 25));
        miInventario.agregarProducto(new Producto("Laptop Gamer", 10));
        miInventario.agregarProducto(new Producto("Mouse Inalámbrico", 50));
        miInventario.agregarProducto(new Producto("Monitor Curvo", 15));
        miInventario.agregarProducto(new Producto("Silla Gamer", 30)); // Nuevo producto
        System.out.println();

        // Demostración de Ordenamiento (Op #3) y Búsqueda (Op #6)
        // Ya no se llaman a .ordenar...(), el reporte sale ordenado.
        System.out.println("--- Estado Inicial del Inventario (Ordenado por TreeMap) ---");
        miInventario.generarReporteExistencias();

        System.out.println("\n--- Realizando operaciones de inventario ---");
        miInventario.registrarEntrada("Laptop Gamer", 5); // Stock será 15
        miInventario.registrarSalida("Mouse Inalámbrico", 10); // Stock será 40
        miInventario.registrarSalida("Teclado Mecánico", 30); // Error de stock
        miInventario.registrarSalida("Webcam HD", 5); // Error no encontrado
        System.out.println();

        System.out.println("\n--- Estado Final del Inventario ---");
        miInventario.generarReporteExistencias();


        // --- PRUEBAS DE OPERACIONES DE LA PARTE B ---

        // 1. Transformación (map)
        List<String> nombres = miInventario.obtenerNombresDeProductos();
        System.out.println(nombres);

        // 2. Filtrado (filter)
        List<Producto> stockBajo = miInventario.obtenerProductosConStockBajo(20);
        stockBajo.forEach(p -> System.out.println("  - " + p)); // Imprime usando toString()

        // 4. Conjuntos (Set operations)
        // Creamos un segundo inventario para la comparación
        Inventario inventarioSecundario = new Inventario();
        inventarioSecundario.agregarProducto(new Producto("Laptop Gamer", 100)); // En común
        inventarioSecundario.agregarProducto(new Producto("Silla Gamer", 50));  // En común
        inventarioSecundario.agregarProducto(new Producto("Impresora 3D", 5)); // No en común

        Set<String> comunes = miInventario.obtenerProductosEnComun(inventarioSecundario);
        System.out.println("Productos en común: " + comunes);

        // 5. Mapas (groupingBy)
        Map<String, List<Producto>> grupos = miInventario.agruparProductosPorStock();
        // Iteramos el Map para mostrar los grupos
        grupos.forEach((rango, lista) -> {
            System.out.println("  Grupo: " + rango);
            lista.forEach(p -> System.out.println("    -> " + p.getNombre()));
        });


        // Reporte final de movimientos
        miInventario.generarReporteMovimientos();
    }
}