public class Main {
    public static void main(String[] args) {

        Inventario miInventario = new Inventario();

        System.out.println("--- Cargando productos iniciales ---");
        miInventario.agregarProducto(new Producto("Teclado Mecánico", 25));
        miInventario.agregarProducto(new Producto("Laptop Gamer", 10));
        miInventario.agregarProducto(new Producto("Mouse Inalámbrico", 50));
        miInventario.agregarProducto(new Producto("Monitor Curvo", 15));
        System.out.println();

        System.out.println("--- Estado Inicial del Inventario (Ordenado por defecto) ---");
        miInventario.generarReporteExistencias();
        
        // NOTA: Las demostraciones de ordenamiento (Burbuja, Nativo)
        // se omiten en esta prueba para centrarnos en Pila y Cola.
        // Puedes descomentarlas si lo deseas.

        System.out.println("\n--- DEMOSTRACIÓN PILA (UNDO) ---");
        System.out.println("Operación 1: Entrada de 5 Laptops");
        miInventario.registrarEntrada("Laptop Gamer", 5); // Stock será 15
        miInventario.generarReporteExistencias();

        System.out.println("Operación 2: Salida de 10 Mouses");
        miInventario.registrarSalida("Mouse Inalámbrico", 10); // Stock será 40
        miInventario.generarReporteExistencias();

        // Aplicamos Undo (debería revertir la salida de 10 Mouses)
        miInventario.deshacerUltimaOperacion(); 
        miInventario.generarReporteExistencias(); // Mouse debería volver a 50
        
        // Aplicamos Undo (debería revertir la entrada de 5 Laptops)
        miInventario.deshacerUltimaOperacion();
        miInventario.generarReporteExistencias(); // Laptop debería volver a 10


        System.out.println("\n--- DEMOSTRACIÓN COLA (PEDIDOS PENDIENTES) ---");
        
        // 1. Intentamos sacar stock que no tenemos (Stock Teclado = 25)
        System.out.println("Pedido 1: Salida de 30 Teclados (Stock 25)");
        miInventario.registrarSalida("Teclado Mecánico", 30); // Generará pedido pendiente
        
        // 2. Intentamos sacar stock que no tenemos (Stock Monitor = 15)
        System.out.println("Pedido 2: Salida de 20 Monitores (Stock 15)");
        miInventario.registrarSalida("Monitor Curvo", 20); // Generará pedido pendiente

        miInventario.generarReporteExistencias(); // El stock sigue igual
        miInventario.generarReportePedidosPendientes(); // Muestra la Cola [Pedido Teclado, Pedido Monitor]

        // 3. Agregamos stock de Teclados (pero no suficiente para el pedido)
        System.out.println("Entrada de 3 Teclados (Stock será 28)");
        miInventario.registrarEntrada("Teclado Mecánico", 3); // No procesa nada aún (necesita 30)
        miInventario.generarReportePedidosPendientes(); // Sigue [Pedido Teclado, Pedido Monitor]

        // 4. Agregamos stock de Monitores (suficiente para el pedido)
        System.out.println("Entrada de 10 Monitores (Stock será 25)");
        // Al registrar entrada, revisa la cola
        miInventario.registrarEntrada("Monitor Curvo", 10); 
        // Debería procesar el Pedido 2 (Monitor)
        // La cola ahora solo tiene [Pedido Teclado]

        System.out.println("\n--- Estado Final del Inventario ---");
        miInventario.generarReporteExistencias(); // Monitor (25-20=5), Teclado (28)
        miInventario.generarReportePedidosPendientes(); // Solo debe quedar el de Teclado
        
        // 5. Agregamos más stock de Teclado (ahora sí alcanza)
        System.out.println("Entrada de 5 Teclados (Stock será 33)");
        miInventario.registrarEntrada("Teclado Mecánico", 5);
        
        System.out.println("\n--- Estado Final (Tras procesar todo) ---");
        miInventario.generarReporteExistencias(); // Teclado (33-30=3)
        miInventario.generarReportePedidosPendientes(); // Debería estar vacía
    }
}