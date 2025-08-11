import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class GestionClientes {
    private Scanner scanner = new Scanner(System.in);
    private HashMap<String, Cliente> mapaClientes = new HashMap<>();

    public void mostrarMenuClientes() {
        int opcion;
        do {
            System.out.println("=== GESTIÓN DE CLIENTES ===");
            System.out.println("1. Alta de cliente");
            System.out.println("2. Baja de cliente");
            System.out.println("3. Modificación de cliente");
            System.out.println("4. Búsqueda de cliente");
            System.out.println("5. Listado de clientes");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consume el salto de línea

            switch (opcion) {
                case 1:
                    altaCliente();
                    break;
                case 2:
                    bajaCliente();
                    break;
                case 3:
                    modificarCliente();
                    break;
                case 4:
                    buscarCliente();
                    break;
                case 5:
                    listarClientes();
                    break;
                case 6:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 6);
    }

    public void altaCliente() {
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese el DNI del cliente: ");
        String dni = scanner.nextLine();

        if (mapaClientes.containsKey(dni)) {
            System.out.println("Error: Ya existe un cliente con ese DNI.");
            return;
        }

        System.out.print("Ingrese el teléfono del cliente: ");
        String telefono = scanner.nextLine();
        System.out.print("Ingrese el email del cliente: ");
        String email = scanner.nextLine();

        Cliente nuevoCliente = new Cliente(nombre, dni, telefono, email);
        mapaClientes.put(dni, nuevoCliente);
        System.out.println("Cliente dado de alta correctamente.");
    }

    public void bajaCliente() {
        System.out.print("Ingrese el DNI del cliente que desea dar de baja: ");
        String dni = scanner.nextLine();

        if (mapaClientes.containsKey(dni)) {
            mapaClientes.remove(dni);
            System.out.println("Cliente dado de baja correctamente.");
        } else {
            System.out.println("No se encontró ningún cliente con ese DNI.");
        }
    }

    public void modificarCliente() {
        System.out.print("Ingrese el DNI del cliente que desea modificar: ");
        String dni = scanner.nextLine();

        if (mapaClientes.containsKey(dni)) {
            Cliente cliente = mapaClientes.get(dni);

            System.out.print("Ingrese el nuevo nombre del cliente (o presione Enter para mantener el actual): ");
            String nuevoNombre = scanner.nextLine();
            if (!nuevoNombre.isEmpty()) {
                cliente.setNombre(nuevoNombre);
            }

            System.out.print("Ingrese el nuevo teléfono del cliente (o presione Enter para mantener el actual): ");
            String nuevoTelefono = scanner.nextLine();
            if (!nuevoTelefono.isEmpty()) {
                cliente.setTelefono(nuevoTelefono);
            }

            System.out.print("Ingrese el nuevo email del cliente (o presione Enter para mantener el actual): ");
            String nuevoEmail = scanner.nextLine();
            if (!nuevoEmail.isEmpty()) {
                cliente.setEmail(nuevoEmail);
            }

            System.out.println("Cliente modificado correctamente.");
        } else {
            System.out.println("No se encontró ningún cliente con ese DNI.");
        }
    }

    public void buscarCliente() {
        System.out.print("Ingrese el DNI del cliente que desea buscar: ");
        String dni = scanner.nextLine();

        if (mapaClientes.containsKey(dni)) {
            Cliente cliente = mapaClientes.get(dni);
            System.out.println("Datos del cliente:");
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("DNI: " + cliente.getDni());
            System.out.println("Teléfono: " + cliente.getTelefono());
            System.out.println("Email: " + cliente.getEmail());
        } else {
            System.out.println("No se encontró ningún cliente con ese DNI.");
        }
    }

    public void listarClientes() {
        if (mapaClientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            System.out.println("Listado de clientes:");
            for (Cliente cliente : mapaClientes.values()) {
                System.out.println("Nombre: " + cliente.getNombre() + ", DNI: " + cliente.getDni() + ", Teléfono: " + cliente.getTelefono() + ", Email: " + cliente.getEmail());
            }
        }
    }
    //Este es el método que falta
    public Cliente buscarClientePorDNI(String dni) {
        if (mapaClientes.containsKey(dni)) {
            return mapaClientes.get(dni);
        } else {
            return null;
        }
    }
}