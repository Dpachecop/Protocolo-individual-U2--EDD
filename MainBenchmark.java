import java.util.Deque;

import diseño_codigo.QueueManual;
import diseño_codigo.StackManual;

import java.util.ArrayDeque;

/**
 * Prueba de rendimiento (Benchmark) que compara la implementación
 * Manual (Fase 1) vs. Nativa (Fase 3) de Pilas y Colas.
 * Cumple con el requisito de la Parte B.3 de la actividad.
 */
public class MainBenchmark {

    // Cambia este valor si la prueba es muy rápida o lenta
    // 100,000 (10^5) o 1,000,000 (10^6) son buenos valores.
    private static final int NUM_OPERACIONES = 1_000_000;

    public static void main(String[] args) {

        System.out.println("Iniciando Benchmark con " + NUM_OPERACIONES + " operaciones...");

        // --- 1. PRUEBA DE PILA (STACK) ---
        System.out.println("\n--- Pruebas de Pila (LIFO) ---");
        
        // --- Stack Manual (Nodos Enlazados) ---
        StackManual<Integer> stackManual = new StackManual<>();
        long startStackManual = System.nanoTime();

        // Push
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            stackManual.push(i);
        }
        // Pop
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            stackManual.pop();
        }
        long endStackManual = System.nanoTime();
        long duracionManualMs = (endStackManual - startStackManual) / 1_000_000;
        System.out.println("StackManual (Nodos): " + duracionManualMs + " ms");

        
        // --- Stack Nativo (ArrayDeque) ---
        Deque<Integer> stackNativo = new ArrayDeque<>();
        long startStackNativo = System.nanoTime();

        // Push (addLast)
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            stackNativo.addLast(i);
        }
        // Pop (removeLast)
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            stackNativo.removeLast();
        }
        long endStackNativo = System.nanoTime();
        long duracionNativaMs = (endStackNativo - startStackNativo) / 1_000_000;
        System.out.println("Stack Nativo (ArrayDeque): " + duracionNativaMs + " ms");


        // --- 2. PRUEBA DE COLA (QUEUE) ---
        System.out.println("\n--- Pruebas de Cola (FIFO) ---");

        // --- Queue Manual (Nodos Enlazados) ---
        QueueManual<Integer> queueManual = new QueueManual<>();
        long startQueueManual = System.nanoTime();

        // Enqueue
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            queueManual.enqueue(i);
        }
        // Dequeue
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            queueManual.dequeue();
        }
        long endQueueManual = System.nanoTime();
        long duracionQueueManualMs = (endQueueManual - startQueueManual) / 1_000_000;
        System.out.println("QueueManual (Nodos): " + duracionQueueManualMs + " ms");

        
        // --- Queue Nativa (ArrayDeque) ---
        Deque<Integer> queueNativo = new ArrayDeque<>();
        long startQueueNativo = System.nanoTime();

        // Enqueue (addLast)
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            queueNativo.addLast(i);
        }
        // Dequeue (removeFirst)
        for (int i = 0; i < NUM_OPERACIONES; i++) {
            queueNativo.removeFirst();
        }
        long endQueueNativo = System.nanoTime();
        long duracionQueueNativaMs = (endQueueNativo - startQueueNativo) / 1_000_000;
        System.out.println("Queue Nativa (ArrayDeque): " + duracionQueueNativaMs + " ms");
        
        System.out.println("\nBenchmark finalizado.");
    }
}