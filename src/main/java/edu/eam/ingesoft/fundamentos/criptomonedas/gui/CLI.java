package edu.eam.ingesoft.fundamentos.criptomonedas.gui;

import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Criptomoneda;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Wallet;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Interfaz de Línea de Comandos (CLI) para el Sistema de Wallet de Criptomonedas.
 * Proporciona un menú interactivo para gestionar el portafolio.
 */
public class CLI {

    private Wallet wallet;
    private Scanner scanner;

    public CLI() {
        this.scanner = new Scanner(System.in);
        this.wallet = new Wallet();
    }

    public static void main(String[] args) {
        CLI cli = new CLI();
        cli.iniciar();
    }

    public void iniciar() {
        mostrarBienvenida();
        configurarWallet();
        menuPrincipal();
    }

    private void mostrarBienvenida() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE WALLET DE CRIPTOMONEDAS          ║");
        System.out.println("║   Versión 1.0 - Fundamentos de Programación              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private void configurarWallet() {
        System.out.print("Ingrese el nombre del dueño del portafolio: ");
        String nombre = scanner.nextLine();
        wallet.setNombreDueno(nombre);
        System.out.println("\n✓ Portafolio creado para: " + nombre);
        presionarEnter();
    }

    private void menuPrincipal() {
        boolean continuar = true;
        while (continuar) {
            limpiarPantalla();
            System.out.println("╔═══════════════════════════════════════════════════════════╗");
            System.out.println("║              MENÚ PRINCIPAL                               ║");
            System.out.println("║  Dueño: " + String.format("%-48s", wallet.getNombreDueno()) + "║");
            System.out.println("╠═══════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Gestión de Criptomonedas                              ║");
            System.out.println("║  2. Registrar Operaciones                                 ║");
            System.out.println("║  3. Análisis de Portafolio                                ║");
            System.out.println("║  4. Reportes y Estadísticas                               ║");
            System.out.println("║  5. Análisis Individual de Criptomoneda                   ║");
            System.out.println("║  0. Salir                                                 ║");
            System.out.println("╚═══════════════════════════════════════════════════════════╝");
            System.out.print("\nSeleccione una opción: ");

            int opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuGestionCriptomonedas();
                    break;
                case 2:
                    menuRegistrarOperaciones();
                    break;
                case 3:
                    menuAnalisisPortafolio();
                    break;
                case 4:
                    menuReportes();
                    break;
                case 5:
                    menuAnalisisIndividual();
                    break;
                case 0:
                    continuar = false;
                    mostrarDespedida();
                    break;
                default:
                    System.out.println("\n✗ Opción inválida. Intente nuevamente.");
                    presionarEnter();
            }
        }
    }

    private void menuGestionCriptomonedas() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         GESTIÓN DE CRIPTOMONEDAS                          ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Agregar nueva criptomoneda                            ║");
        System.out.println("║  2. Listar criptomonedas                                  ║");
        System.out.println("║  3. Buscar criptomoneda                                   ║");
        System.out.println("║  0. Volver al menú principal                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.print("\nSeleccione una opción: ");

        int opcion = leerEntero();

        switch (opcion) {
            case 1:
                agregarCriptomoneda();
                break;
            case 2:
                listarCriptomonedas();
                break;
            case 3:
                buscarCriptomoneda();
                break;
            case 0:
                return;
            default:
                System.out.println("\n✗ Opción inválida.");
                presionarEnter();
        }
    }

    private void agregarCriptomoneda() {
        System.out.println("\n--- AGREGAR NUEVA CRIPTOMONEDA ---");
        System.out.print("Nombre (ej: Bitcoin): ");
        String nombre = scanner.nextLine();
        System.out.print("Símbolo (ej: BTC): ");
        String simbolo = scanner.nextLine().toUpperCase();

        if (wallet.existeCriptomoneda(simbolo)) {
            System.out.println("\n✗ Ya existe una criptomoneda con el símbolo: " + simbolo);
        } else {
            wallet.agregarCriptomoneda(nombre, simbolo);
            System.out.println("\n✓ Criptomoneda agregada exitosamente: " + nombre + " (" + simbolo + ")");
        }
        presionarEnter();
    }

    private void listarCriptomonedas() {
        System.out.println("\n--- CRIPTOMONEDAS EN EL PORTAFOLIO ---");
        ArrayList<Criptomoneda> criptos = wallet.getCriptomonedas();

        if (criptos.isEmpty()) {
            System.out.println("\nNo hay criptomonedas en el portafolio.");
        } else {
            System.out.println("\n" + String.format("%-20s %-10s %-15s %-15s", "NOMBRE", "SÍMBOLO", "CANTIDAD", "OPERACIONES"));
            System.out.println("─".repeat(70));
            for (Criptomoneda cripto : criptos) {
                System.out.println(String.format("%-20s %-10s %-15.4f %-15d",
                    cripto.getNombre(),
                    cripto.getSimbolo(),
                    cripto.getCantidadActual(),
                    cripto.getOperaciones().size()
                ));
            }
        }
        presionarEnter();
    }

    private void buscarCriptomoneda() {
        System.out.print("\nIngrese el símbolo de la criptomoneda: ");
        String simbolo = scanner.nextLine().toUpperCase();

        Criptomoneda cripto = wallet.buscarCriptomoneda(simbolo);
        if (cripto == null) {
            System.out.println("\n✗ No se encontró la criptomoneda: " + simbolo);
        } else {
            System.out.println("\n✓ Criptomoneda encontrada:");
            System.out.println("   Nombre: " + cripto.getNombre());
            System.out.println("   Símbolo: " + cripto.getSimbolo());
            System.out.println("   Cantidad actual: " + String.format("%.4f", cripto.getCantidadActual()));
            System.out.println("   Operaciones: " + cripto.getOperaciones().size());
        }
        presionarEnter();
    }

    private void menuRegistrarOperaciones() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         REGISTRAR OPERACIONES                             ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Registrar Compra                                      ║");
        System.out.println("║  2. Registrar Venta                                       ║");
        System.out.println("║  0. Volver al menú principal                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.print("\nSeleccione una opción: ");

        int opcion = leerEntero();

        switch (opcion) {
            case 1:
                registrarCompra();
                break;
            case 2:
                registrarVenta();
                break;
            case 0:
                return;
            default:
                System.out.println("\n✗ Opción inválida.");
                presionarEnter();
        }
    }

    private void registrarCompra() {
        System.out.println("\n--- REGISTRAR COMPRA ---");
        System.out.print("Símbolo de la criptomoneda: ");
        String simbolo = scanner.nextLine().toUpperCase();

        if (!wallet.existeCriptomoneda(simbolo)) {
            System.out.println("\n✗ La criptomoneda no existe. Créela primero.");
            presionarEnter();
            return;
        }

        System.out.print("Cantidad: ");
        double cantidad = leerDouble();
        System.out.print("Precio unitario: ");
        double precio = leerDouble();
        System.out.print("Día de la semana: ");
        String dia = scanner.nextLine();
        System.out.print("Hora (0-23): ");
        int hora = leerEntero();

        wallet.registrarCompra(simbolo, cantidad, precio, dia, hora);
        System.out.println("\n✓ Compra registrada exitosamente");
        System.out.println("   " + cantidad + " " + simbolo + " a $" + precio);
        presionarEnter();
    }

    private void registrarVenta() {
        System.out.println("\n--- REGISTRAR VENTA ---");
        System.out.print("Símbolo de la criptomoneda: ");
        String simbolo = scanner.nextLine().toUpperCase();

        if (!wallet.existeCriptomoneda(simbolo)) {
            System.out.println("\n✗ La criptomoneda no existe.");
            presionarEnter();
            return;
        }

        System.out.print("Cantidad: ");
        double cantidad = leerDouble();
        System.out.print("Precio unitario: ");
        double precio = leerDouble();
        System.out.print("Día de la semana: ");
        String dia = scanner.nextLine();
        System.out.print("Hora (0-23): ");
        int hora = leerEntero();

        wallet.registrarVenta(simbolo, cantidad, precio, dia, hora);
        System.out.println("\n✓ Venta registrada exitosamente");
        System.out.println("   " + cantidad + " " + simbolo + " a $" + precio);
        presionarEnter();
    }

    private void menuAnalisisPortafolio() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         ANÁLISIS DE PORTAFOLIO                            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("VALORES TOTALES:");
        System.out.println("   Invertido:    $" + String.format("%,.2f", wallet.calcularValorTotalInvertido()));
        System.out.println("   Recuperado:   $" + String.format("%,.2f", wallet.calcularValorTotalRecuperado()));
        System.out.println("   Ganancia:     $" + String.format("%,.2f", wallet.calcularGananciaTotalPortafolio()));
        System.out.println("   Comisiones:   $" + String.format("%,.2f", wallet.calcularComisionesTotalesPortafolio()));
        System.out.println();

        Criptomoneda mejor = wallet.obtenerCriptoConMejorRentabilidad();
        if (mejor != null) {
            System.out.println("MEJOR INVERSIÓN:");
            System.out.println("   " + mejor.getNombre() + " (" + mejor.getSimbolo() + ")");
            System.out.println("   Rentabilidad: " + String.format("%.2f", mejor.getRentabilidadPorcentaje()) + "%");
            System.out.println();
        }

        Criptomoneda peor = wallet.obtenerCriptoConPeorRentabilidad();
        if (peor != null) {
            System.out.println("PEOR INVERSIÓN:");
            System.out.println("   " + peor.getNombre() + " (" + peor.getSimbolo() + ")");
            System.out.println("   Rentabilidad: " + String.format("%.2f", peor.getRentabilidadPorcentaje()) + "%");
            System.out.println();
        }

        System.out.println("ESTADÍSTICAS:");
        System.out.println("   Total operaciones: " + wallet.contarTotalOperaciones());
        System.out.println("   Día más operado: " + wallet.obtenerDiaMasOperado());
        System.out.println("   Período más operado: " + wallet.obtenerPeriodoMasOperado());

        presionarEnter();
    }

    private void menuReportes() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         REPORTES Y ESTADÍSTICAS                           ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Reporte completo del portafolio                       ║");
        System.out.println("║  2. Criptomonedas con ganancias                           ║");
        System.out.println("║  3. Criptomonedas con pérdidas                            ║");
        System.out.println("║  4. Criptomonedas sin ventas (HODL)                       ║");
        System.out.println("║  0. Volver al menú principal                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.print("\nSeleccione una opción: ");

        int opcion = leerEntero();

        switch (opcion) {
            case 1:
                mostrarReporteCompleto();
                break;
            case 2:
                mostrarCriptosConGanancias();
                break;
            case 3:
                mostrarCriptosConPerdidas();
                break;
            case 4:
                mostrarCriptosSinVentas();
                break;
            case 0:
                return;
            default:
                System.out.println("\n✗ Opción inválida.");
                presionarEnter();
        }
    }

    private void mostrarReporteCompleto() {
        limpiarPantalla();
        System.out.println(wallet.generarReporteCompleto());
        presionarEnter();
    }

    private void mostrarCriptosConGanancias() {
        System.out.println("\n--- CRIPTOMONEDAS CON GANANCIAS ---");
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosConGanancias();

        if (criptos.isEmpty()) {
            System.out.println("\nNo hay criptomonedas con ganancias.");
        } else {
            for (Criptomoneda cripto : criptos) {
                System.out.println("   " + cripto.getNombre() + " (" + cripto.getSimbolo() + "): $" +
                    String.format("%,.2f", cripto.getGananciaRealizada()) + " (" +
                    String.format("%.2f", cripto.getRentabilidadPorcentaje()) + "%)");
            }
        }
        presionarEnter();
    }

    private void mostrarCriptosConPerdidas() {
        System.out.println("\n--- CRIPTOMONEDAS CON PÉRDIDAS ---");
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosConPerdidas();

        if (criptos.isEmpty()) {
            System.out.println("\nNo hay criptomonedas con pérdidas.");
        } else {
            for (Criptomoneda cripto : criptos) {
                System.out.println("   " + cripto.getNombre() + " (" + cripto.getSimbolo() + "): $" +
                    String.format("%,.2f", cripto.getGananciaRealizada()) + " (" +
                    String.format("%.2f", cripto.getRentabilidadPorcentaje()) + "%)");
            }
        }
        presionarEnter();
    }

    private void mostrarCriptosSinVentas() {
        System.out.println("\n--- CRIPTOMONEDAS SIN VENTAS (HODL) ---");
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosSinVentas();

        if (criptos.isEmpty()) {
            System.out.println("\nNo hay criptomonedas sin ventas.");
        } else {
            for (Criptomoneda cripto : criptos) {
                System.out.println("   " + cripto.getNombre() + " (" + cripto.getSimbolo() + "): " +
                    String.format("%.4f", cripto.getCantidadActual()) + " unidades");
            }
        }
        presionarEnter();
    }

    private void menuAnalisisIndividual() {
        System.out.print("\nIngrese el símbolo de la criptomoneda: ");
        String simbolo = scanner.nextLine().toUpperCase();

        Criptomoneda cripto = wallet.buscarCriptomoneda(simbolo);
        if (cripto == null) {
            System.out.println("\n✗ No se encontró la criptomoneda: " + simbolo);
            presionarEnter();
            return;
        }

        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  ANÁLISIS: " + String.format("%-48s", cripto.getNombre() + " (" + cripto.getSimbolo() + ")") + "║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("CANTIDADES:");
        System.out.println("   Compradas: " + String.format("%.4f", cripto.getCantidadComprada()));
        System.out.println("   Vendidas:  " + String.format("%.4f", cripto.getCantidadVendida()));
        System.out.println("   Actual:    " + String.format("%.4f", cripto.getCantidadActual()));
        System.out.println();
        System.out.println("FINANCIERO:");
        System.out.println("   Invertido:        $" + String.format("%,.2f", cripto.getDineroInvertido()));
        System.out.println("   Recuperado:       $" + String.format("%,.2f", cripto.getDineroRecuperado()));
        System.out.println("   Precio promedio compra: $" + String.format("%,.2f", cripto.getPrecioPromedioCompra()));

        if (cripto.tieneVentas()) {
            System.out.println("   Precio promedio venta:  $" + String.format("%,.2f", cripto.getPrecioPromedioVenta()));
            System.out.println("   Ganancia realizada: $" + String.format("%,.2f", cripto.getGananciaRealizada()));
            System.out.println("   Rentabilidad: " + String.format("%.2f", cripto.getRentabilidadPorcentaje()) + "%");
        }

        System.out.println("   Comisiones: $" + String.format("%,.2f", cripto.getComisionesTotales()));
        System.out.println();

        if (cripto.getCantidadActual() > 0) {
            System.out.print("Ingrese el precio actual de mercado para análisis (0 para omitir): ");
            double precioActual = leerDouble();
            if (precioActual > 0) {
                System.out.println();
                System.out.println("ANÁLISIS CON PRECIO ACTUAL:");
                System.out.println("   Ganancia no realizada: $" + String.format("%,.2f", cripto.getGananciaNoRealizada(precioActual)));
                System.out.println("   Precio break-even: $" + String.format("%,.2f", cripto.getPrecioBreakEven()));
            }
        }

        System.out.println();
        System.out.println("OPERACIONES: " + cripto.getOperaciones().size());
        System.out.println("ESTADO: " + cripto.getEstado());

        presionarEnter();
    }

    private void mostrarDespedida() {
        limpiarPantalla();
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║          GRACIAS POR USAR EL SISTEMA                      ║");
        System.out.println("║                                                           ║");
        System.out.println("║     Sistema de Wallet de Criptomonedas v1.0              ║");
        System.out.println("║     Fundamentos de Programación - EAM                     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    // Métodos auxiliares

    private void limpiarPantalla() {
        // Intenta limpiar la pantalla (funciona en la mayoría de terminales)
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Si falla, simplemente imprime líneas en blanco
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    private void presionarEnter() {
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }

    private int leerEntero() {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingrese un número entero válido: ");
            }
        }
    }

    private double leerDouble() {
        while (true) {
            try {
                double valor = Double.parseDouble(scanner.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingrese un número válido: ");
            }
        }
    }
}
