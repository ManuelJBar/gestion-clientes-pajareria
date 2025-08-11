import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class GestionVentas {
    private Scanner scanner = new Scanner(System.in);
    private ArrayList<Venta> listaVentas = new ArrayList<>();
    private GestionClientes gestionClientes;
    private GestionPajaros gestionPajaros;

    public GestionVentas(GestionClientes gestionClientes, GestionPajaros gestionPajaros) {
        this.gestionClientes = gestionClientes;
        this.gestionPajaros = gestionPajaros;
    }

    public void mostrarMenuVentas() {
        int opcion;
        do {
            System.out.println("=== GESTIÓN DE VENTAS ===");
            System.out.println("1. Crear nueva venta");
            System.out.println("2. Mostrar todas las ventas");
            System.out.println("3. Mostrar ventas por cliente");
            System.out.println("4. Mostrar importe total de cada venta");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consume el salto de línea

            switch (opcion) {
                case 1:
                    crearVenta();
                    break;
                case 2:
                    mostrarTodasLasVentas();
                    break;
                case 3:
                    mostrarVentasPorCliente();
                    break;
                case 4:
                    mostrarImporteTotalDeCadaVenta();
                    break;
                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 5);
    }

    public void crearVenta() {
        System.out.println("=== CREAR NUEVA VENTA ===");

        // 1. Seleccionar cliente
        Cliente cliente = seleccionarCliente();
        if (cliente == null) {
            System.out.println("Venta cancelada.");
            return;
        }

        // 2. Crear la venta
        Venta nuevaVenta = new Venta(cliente, LocalDate.now());

        // 3. Agregar pájaros a la venta
        agregarPajarosAVenta(nuevaVenta);

        // 4. Agregar la venta a la lista de ventas
        listaVentas.add(nuevaVenta);

        System.out.println("Venta creada correctamente.");
    }

    private Cliente seleccionarCliente() {
        System.out.println("=== SELECCIONAR CLIENTE ===");
        gestionClientes.listarClientes(); // Muestra la lista de clientes
        System.out.print("Ingrese el DNI del cliente (o 'cancelar' para cancelar): ");
        String dni = scanner.nextLine();

        if (dni.equalsIgnoreCase("cancelar")) {
            return null;
        }

        Cliente cliente = gestionClientes.buscarClientePorDNI(dni); // Busca el cliente por DNI
        if (cliente == null) {
            System.out.println("No se encontró ningún cliente con ese DNI.");
            return seleccionarCliente(); // Llama recursivamente al método para que intente de nuevo
        }

        return cliente;
    }

    private void agregarPajarosAVenta(Venta venta) {
        System.out.println("=== AGREGAR PÁJAROS A LA VENTA ===");
        gestionPajaros.listarPajaros(); // Muestra la lista de pájaros

        String continuar;
        do {
            System.out.print("Ingrese la especie del pájaro que desea agregar (o 'cancelar' para terminar): ");
            String especie = scanner.nextLine();

            if (especie.equalsIgnoreCase("cancelar")) {
                break;
            }

            Pajaro pajaro = gestionPajaros.buscarPajaroPorEspecie(especie); // Busca el pájaro por especie
            if (pajaro == null) {
                System.out.println("No se encontró ningún pájaro con esa especie.");
            } else {
                venta.agregarPajaro(pajaro); // Agrega el pájaro a la venta
                System.out.println("Pájaro agregado a la venta.");
            }

            System.out.print("¿Desea agregar otro pájaro? (s/n): ");
            continuar = scanner.nextLine();
        } while (continuar.equalsIgnoreCase("s"));
    }

    public void mostrarTodasLasVentas() {
        // Aquí iría la lógica para mostrar todas las ventas realizadas
    }

    public void mostrarVentasPorCliente() {
        // Aquí iría la lógica para mostrar las ventas de un cliente específico
    }

    public void mostrarImporteTotalDeCadaVenta() {
        // Aquí iría la lógica para mostrar el importe total de cada venta
    }
}