package teatromoro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Clase Entrada
class Entrada {
    int numero;
    String ubicacion;
    boolean esEstudiante;
    boolean esTerceraEdad;
    double precioFinal;

    Entrada(int numero, String ubicacion, boolean esEstudiante, boolean esTerceraEdad, double precioFinal) {
        this.numero = numero;
        this.ubicacion = ubicacion;
        this.esEstudiante = esEstudiante;
        this.esTerceraEdad = esTerceraEdad;
        this.precioFinal = precioFinal;
    }

    // Mostrar información de la entrada
    void mostrarInfo() {
        System.out.println("Entrada #" + numero +
                " | Ubicación: " + ubicacion +
                " | Estudiante: " + esEstudiante +
                " | Tercera Edad: " + esTerceraEdad +
                " | Precio Final: $" + precioFinal);
    }
}

public class TeatroMoro {
    static String nombreTeatro = "Teatro Moro";
    static int capacidad = 100;
    static int entradasDisponibles = 100;
    static int contadorEntradas = 0;
    static int totalVendidas = 0;
    static double ingresosTotales = 0;

    // Lista para almacenar entradas vendidas
    static List<Entrada> listaEntradas = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            mostrarMenu();
            System.out.print("Elige opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1 -> venderEntrada(sc);
                case 2 -> mostrarPromociones();
                case 3 -> buscarEntradas(sc);
                case 4 -> eliminarEntrada(sc);
                case 5 -> verEstadisticas();
                case 0 -> {
                    System.out.println("¡Gracias por usar el sistema!");
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    // Menú principal
    static void mostrarMenu() {
        System.out.println("\n=== " + nombreTeatro + " ===");
        System.out.println("1) Vender entrada");
        System.out.println("2) Promociones");
        System.out.println("3) Buscar entradas");
        System.out.println("4) Eliminar entrada");
        System.out.println("5) Ver estadísticas");
        System.out.println("0) Salir");
    }

    // Venta de entradas
    static void venderEntrada(Scanner sc) {
        if (entradasDisponibles <= 0) {
            System.out.println("No hay entradas disponibles.");
            return;
        }

        System.out.print("Ingrese ubicación (VIP/Platea/General): ");
        String ubicacion = sc.nextLine().trim().toUpperCase();

        double precioBase;
        if (ubicacion.equals("VIP")) {
            precioBase = 20000;
        } else if (ubicacion.equals("PLATEA")) {
            precioBase = 15000;
        } else if (ubicacion.equals("GENERAL")) {
            precioBase = 10000;
        } else {
            System.out.println("Ubicación no válida.");
            return;
        }

        System.out.print("¿Es estudiante? (S/N): ");
        boolean esEstudiante = sc.nextLine().equalsIgnoreCase("S");

        System.out.print("¿Es tercera edad? (S/N): ");
        boolean esTerceraEdad = sc.nextLine().equalsIgnoreCase("S");

        double descuento = 0;
        if (esTerceraEdad) {
            descuento = 0.15;
        } else if (esEstudiante) {
            descuento = 0.10;
        }

        double precioFinal = precioBase * (1 - descuento);

        contadorEntradas++;
        Entrada e = new Entrada(contadorEntradas, ubicacion, esEstudiante, esTerceraEdad, precioFinal);
        listaEntradas.add(e);

        totalVendidas++;
        ingresosTotales += precioFinal;
        entradasDisponibles--;

        System.out.println("Entrada vendida con éxito:");
        e.mostrarInfo();
    }

    // Mostrar promociones
    static void mostrarPromociones() {
        System.out.println("\n=== Promociones Disponibles ===");
        System.out.println("- 10% de descuento para estudiantes");
        System.out.println("- 15% de descuento para tercera edad");
        System.out.println("- Compra de 3 o más entradas: 5% adicional");
        System.out.println("- Compra de 5 o más entradas: 10% adicional");
    }

    // Buscar entradas
    static void buscarEntradas(Scanner sc) {
        System.out.println("\nBuscar por:");
        System.out.println("1) Número");
        System.out.println("2) Ubicación");
        System.out.println("3) Tipo (Estudiante/Tercera Edad)");
        System.out.print("Opción: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        boolean encontrado = false;

        switch (tipo) {
            case 1 -> {
                System.out.print("Número de entrada: ");
                int num = sc.nextInt();
                sc.nextLine();
                for (Entrada e : listaEntradas) {
                    if (e.numero == num) {
                        e.mostrarInfo();
                        encontrado = true;
                    }
                }
            }
            case 2 -> {
                System.out.print("Ubicación a buscar (VIP/PLATEA/GENERAL): ");
                String ub = sc.nextLine().toUpperCase();
                for (Entrada e : listaEntradas) {
                    if (e.ubicacion.equals(ub)) {
                        e.mostrarInfo();
                        encontrado = true;
                    }
                }
            }
            case 3 -> {
                System.out.print("Buscar tipo (E=Estudiante, T=Tercera Edad): ");
                String tipoStr = sc.nextLine().toUpperCase();
                for (Entrada e : listaEntradas) {
                    if ((tipoStr.equals("E") && e.esEstudiante) ||
                        (tipoStr.equals("T") && e.esTerceraEdad)) {
                        e.mostrarInfo();
                        encontrado = true;
                    }
                }
            }
            default -> System.out.println("Opción inválida.");
        }

        if (!encontrado) {
            System.out.println("No se encontraron resultados.");
        }
    }

    // Eliminar entradas
    static void eliminarEntrada(Scanner sc) {
        System.out.print("Número de entrada a eliminar: ");
        int num = sc.nextInt();
        sc.nextLine();

        for (Entrada e : listaEntradas) {
            if (e.numero == num) {
                listaEntradas.remove(e);
                ingresosTotales -= e.precioFinal;
                entradasDisponibles++;
                totalVendidas--;
                System.out.println("Entrada eliminada correctamente.");
                return;
            }
        }
        System.out.println("No se encontró la entrada.");
    }

    // Ver estadísticas
    static void verEstadisticas() {
        System.out.println("\n=== Estadísticas ===");
        System.out.println("Capacidad total: " + capacidad);
        System.out.println("Entradas disponibles: " + entradasDisponibles);
        System.out.println("Entradas vendidas: " + totalVendidas);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}
