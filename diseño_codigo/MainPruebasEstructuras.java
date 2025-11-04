package diseño_codigo;
/**
 * Clase de prueba para StackManual y QueueManual (Validación Parte A.3).
 */
public class MainPruebasEstructuras {

    public static void main(String[] args) {
        
        System.out.println("--- 1. PRUEBAS BÁSICAS STACKMANUAL ---");
        StackManual<String> miPila = new StackManual<>();
        System.out.println("Pila nueva. ¿Está vacía? " + miPila.isEmpty()); // true
        
        miPila.push("A");
        miPila.push("B");
        miPila.push("C");
        
        System.out.println("Pila actual: " + miPila);
        System.out.println("Tamaño: " + miPila.size()); // 3
        System.out.println("Cima (peek): " + miPila.peek()); // C
        
        String valPop = miPila.pop();
        System.out.println("Valor de pop(): " + valPop); // C
        System.out.println("Pila tras pop: " + miPila); // [B, A]
        
        miPila.clear();
        System.out.println("Pila tras clear. ¿Está vacía? " + miPila.isEmpty()); // true
        System.out.println("Tamaño: " + miPila.size()); // 0

        System.out.println("\n--- 2. PRUEBAS BÁSICAS QUEUEMANUAL ---");
        QueueManual<Integer> miCola = new QueueManual<>();
        System.out.println("Cola nueva. ¿Está vacía? " + miCola.isEmpty()); // true

        miCola.enqueue(10);
        miCola.enqueue(20);
        miCola.enqueue(30);

        System.out.println("Cola actual: " + miCola);
        System.out.println("Tamaño: " + miCola.size()); // 3
        System.out.println("Frente (front): " + miCola.front()); // 10

        int valDeq = miCola.dequeue();
        System.out.println("Valor de dequeue(): " + valDeq); // 10
        System.out.println("Cola tras dequeue: " + miCola); // [20, 30]

        miCola.clear();
        System.out.println("Cola tras clear. ¿Está vacía? " + miCola.isEmpty()); // true
        System.out.println("Tamaño: " + miCola.size()); // 0


        System.out.println("\n--- 3. PRUEBAS DE CASOS BORDE (EXCEPCIONES) ---");
        // Prueba 1: Pop en Pila Vacía
        try {
            miPila.pop();
        } catch (EmptyStackException e) {
            System.out.println("ÉXITO (Pila): Se capturó la excepción esperada: " + e.getMessage());
        }

        // Prueba 2: Peek en Pila Vacía
        try {
            miPila.peek();
        } catch (EmptyStackException e) {
            System.out.println("ÉXITO (Pila): Se capturó la excepción esperada: " + e.getMessage());
        }

        // Prueba 3: Dequeue en Cola Vacía
        try {
            miCola.dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("ÉXITO (Cola): Se capturó la excepción esperada: " + e.getMessage());
        }
        
        // Prueba 4: Front en Cola Vacía
        try {
            miCola.front();
        } catch (EmptyQueueException e) {
            System.out.println("ÉXITO (Cola): Se capturó la excepción esperada: " + e.getMessage());
        }
    }
}
