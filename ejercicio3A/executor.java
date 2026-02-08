package ejercicio3A;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class executor {

    public static void main(String[] args) {
        // 1. Inicializamos el monitor (la cola compartida)
        pedidosEnCola monitor = new pedidosEnCola();
        
        // 2. Creamos el pool de hilos (1 camarero + 2 cocineros = 3 hilos)
        ExecutorService pool = Executors.newFixedThreadPool(3);

        System.out.println("--- Restaurante abierto: Empezando jornada ---");

        // 3. Lanzamos las tareas al pool
        pool.execute(new camarero(monitor));
        pool.execute(new cocinero(monitor, "Cocinero-Juan"));
        pool.execute(new cocinero(monitor, "Cocinero-Pepe"));

        // 4. Cierre ordenado
        pool.shutdown();

        try {
            // Esperamos a que terminen de cocinar todo (máximo 5 minutos)
            if (!pool.awaitTermination(5, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
        }

        System.out.println("--- Jornada terminada: Restaurante cerrado ---");
    }
    
}
