import java.util.ArrayList;
import java.util.Scanner;

public class GestionPajaros {
    private Scanner scanner = new Scanner(System.in);
    private ArrayList<Pajaro> listaPajaros = new ArrayList<>();

    public void mostrarMenuPajaros() {
        int opcion;
        do {
            System.out.println("=== GESTIÓN DE PÁJAROS ===");
            System.out.println("1. Alta de pájaro");
            System.out.println("2. Listado de pájaros");
            System.out.println("3. Búsqueda por especie");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consume el salto de línea

            switch (opcion) {
                case 1:
                    altaPajaro();
                    break;
                case 2:
                    listarPajaros();
                    break;
                case 3:
                    buscarPorEspecie();
                    break;
                case 4:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }

    public void altaPajaro() {
        System.out.print("Ingrese la especie del pájaro: ");
        String especie = scanner.nextLine();
        System.out.print("Ingrese el color del pájaro: ");
        String color = scanner.nextLine();
        System.out.print("Ingrese el precio del pájaro: ");
        double precio = scanner.nextDouble();
        scanner.nextLine(); // Consume el salto de línea

        Pajaro nuevoPajaro = new Pajaro(especie, color, precio);
        listaPajaros.add(nuevoPajaro);
        System.out.println("Pájaro dado de alta correctamente.");
    }

    public void listarPajaros() {
        if (listaPajaros.isEmpty()) {
            System.out.println("No hay pájaros registrados.");
        } else {
            System.out.println("Listado de pájaros:");
            for (Pajaro pajaro : listaPajaros) {
                System.out.println("Especie: " + pajaro.getEspecie() + ", Color: " + pajaro.getColor() + ", Precio: " + pajaro.getPrecio());
            }
        }
    }

    public void buscarPorEspecie() {
        System.out.print("Ingrese la especie del pájaro que desea buscar: ");
        String especieBuscada = scanner.nextLine();
        Pajaro pajaro = buscarPajaroPorEspecie(especieBuscada);

        if (pajaro != null) {
            System.out.println("Especie: " + pajaro.getEspecie() + ", Color: " + pajaro.getColor() + ", Precio: " + pajaro.getPrecio());
        } else {
            System.out.println("No se encontraron pájaros de la especie " + especieBuscada);
        }
    }

    public Pajaro buscarPajaroPorEspecie(String especieBuscada) {
        for (Pajaro pajaro : listaPajaros) {
            if (pajaro.getEspecie().equalsIgnoreCase(especieBuscada)) {
                return pajaro;
            }
        }
        return null;
    }
}