import java.util.*;
// CLASE PRINCIPAL SOLO ESTA TIENE LAS ENTRADAS DE TEXTO
public class VistaConsola {
    private Controlador controlador;
    private Scanner scanner;

    public VistaConsola(Controlador controlador) {
        this.controlador = controlador;
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion = -1;
        while(opcion != 0) {
            System.out.println("\n--- Menú de Dispositivos ---");
            System.out.println("1. Listar todos los dispositivos");
            System.out.println("2. Buscar dispositivo por ID");
            System.out.println("3. Buscar dispositivo por nombre");
            System.out.println("4. Ordenar dispositivos por consumo");
            System.out.println("0. Salir");
            System.out.print("Elija opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            ejecutarOpcion(opcion);
        }
    }

    public void ejecutarOpcion(int opcion) {
        switch(opcion) {
            case 1:
                mostrarLista(controlador.listar());
                break;
            case 2:
                System.out.print("Ingrese ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                Dispositivo d = controlador.buscarPorId(id);
                if(d != null) System.out.println(d);
                else System.out.println("No encontrado");
                break;
            case 3:
                System.out.print("Ingrese nombre: ");
                String nombre = scanner.nextLine();
                List<Dispositivo> lista = controlador.buscarPorNombre(nombre);
                mostrarLista(lista);
                break;
            case 4:
                controlador.ordenarPorConsumo();
                System.out.println("Dispositivos ordenados por consumo:");
                mostrarLista(controlador.listar());
                break;
            case 0:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    public void mostrarLista(List<Dispositivo> lista) {
        if(lista.isEmpty()) {
            System.out.println("No hay dispositivos encontrados.");
        } else {
            for(Dispositivo d : lista) {
                System.out.println(d);
            }
        }
    }
}