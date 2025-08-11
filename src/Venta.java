import java.time.LocalDate;
import java.util.ArrayList;

public class Venta {
    private Cliente cliente;
    private LocalDate fecha;
    private ArrayList<Pajaro> lineasDeVenta;

    public Venta(Cliente cliente, LocalDate fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.lineasDeVenta = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public ArrayList<Pajaro> getLineasDeVenta() {
        return lineasDeVenta;
    }

    public void agregarPajaro(Pajaro pajaro) {
        lineasDeVenta.add(pajaro);
    }

    public double calcularTotal() {
        double total = 0;
        for (Pajaro pajaro : lineasDeVenta) {
            total += pajaro.getPrecio();
        }
        return total;
    }
}