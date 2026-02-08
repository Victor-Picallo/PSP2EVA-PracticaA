package ejercicio3A;

import java.util.LinkedList;
import java.util.Queue;

public class pedidosEnCola {
    private final Queue<pedido> cola = new LinkedList<>();
    private final int CAPACIDAD = 5;
    private int totalProducidos = 0;
    private final int MAX_PEDIDOS = 20;

    public synchronized void producir(pedido p) throws InterruptedException {
        while (cola.size() == CAPACIDAD) {
            wait();
        }
        cola.add(p);
        totalProducidos++;
        System.out.println("[COLA] Nuevo pedido. En espera: " + cola.size());
        notifyAll();
    }

    public synchronized pedido consumir() throws InterruptedException {
        while (cola.isEmpty()) {
            if (totalProducidos == MAX_PEDIDOS) return null;
            wait();
        }
        pedido p = cola.poll();
        notifyAll();
        return p;
    }

    public synchronized boolean quedanPedidos() {
        return totalProducidos < MAX_PEDIDOS || !cola.isEmpty();
    }

    public int getTotalProducidos() { return totalProducidos; }
    public int getMAX_PEDIDOS() { return MAX_PEDIDOS; }
}