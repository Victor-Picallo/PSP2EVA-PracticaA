package ejercicio3A;

import java.util.Random;

public class camarero implements Runnable {
    private final pedidosEnCola cola;

    public camarero(pedidosEnCola cola) {
        this.cola = cola;
    }

    @Override
    public void run() {
        String[] platos = {"Pizza", "Pasta", "Burger", "Sopa"};
        Random rnd = new Random();
        try {
            while (cola.getTotalProducidos() < cola.getMAX_PEDIDOS()) {
                pedido p = new pedido(rnd.nextInt(10) + 1, platos[rnd.nextInt(4)], rnd.nextInt(3) + 1);
                cola.producir(p);
                // Espera aleatoria de 1-3 segundos
                Thread.sleep((rnd.nextInt(3) + 1) * 1000);
            }
            System.out.println(">>> Camarero: He terminado de tomar los 20 pedidos.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
