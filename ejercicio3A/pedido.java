package ejercicio3A;

public class pedido {

    private int mesa;
    private String plato;
    private int tiempoPreparacion;

    public pedido(int mesa, String plato, int tiempoPreparacion) {
        this.mesa = mesa;
        this.plato = plato;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    @Override
    public String toString() {
        return "Mesa " + mesa + " - " + plato + " (" + tiempoPreparacion + "s)";
    }

    public int getTiempoPreparacion() { return tiempoPreparacion; }
    
}
