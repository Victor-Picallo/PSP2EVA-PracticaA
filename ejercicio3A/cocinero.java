package ejercicio3A;

public class cocinero implements Runnable {
    private final pedidosEnCola cola;
    private final String nombre;

    public cocinero(pedidosEnCola cola, String nombre) {
        this.cola = cola;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            while (cola.quedanPedidos()) {
                pedido p = cola.consumir();
                if (p != null) {
                    System.out.println(nombre + " empieza: " + p);
                    Thread.sleep(p.getTiempoPreparacion() * 1000);
                    System.out.println(nombre + " TERMINADO: " + p);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
