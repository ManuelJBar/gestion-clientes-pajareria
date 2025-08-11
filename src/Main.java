import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Instancia las clases para cada funcionalidad
        GestionClientes gestionClientes = new GestionClientes();
        GestionPajaros gestionPajaros = new GestionPajaros();
        GestionVentas gestionVentas = new GestionVentas(gestionClientes, gestionPajaros);

        do {
            System.out.println("=== MENÚ PRINCIPAL ===");
            System.out.println("1. Gestión de clientes");
            System.out.println("2. Gestión de pájaros");
            System.out.println("3. Realizar venta");
            System.out.println("4. Mostrar ventas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consume el salto de línea

            switch (opcion) {
                case 1:
                    gestionClientes.mostrarMenuClientes();
                    break;
                case 2:
                    gestionPajaros.mostrarMenuPajaros(); // Corrección: mostrarMenuPajaros()
                    break;
                case 3:
                    gestionVentas.crearVenta();
                    break;
                case 4:
                    gestionVentas.mostrarMenuVentas();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}