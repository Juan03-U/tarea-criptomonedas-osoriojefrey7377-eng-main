package edu.eam.ingesoft.fundamentos.criptomonedas;

import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Criptomoneda;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Wallet;

/**
 * Clase principal para probar el sistema de wallet de criptomonedas.
 *
 * Esta clase crea un escenario de uso con múltiples criptomonedas y operaciones
 * para demostrar el funcionamiento del sistema.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE WALLET DE CRIPTOMONEDAS ===\n");

        // Crear el portafolio
        Wallet miWallet = new Wallet("Juan Pérez");

        // ===========================================================
        // CASO 1: Agregar criptomonedas al portafolio
        // ===========================================================
        System.out.println("--- Agregando Criptomonedas ---");
        miWallet.agregarCriptomoneda("Bitcoin", "BTC");
        miWallet.agregarCriptomoneda("Ethereum", "ETH");
        miWallet.agregarCriptomoneda("Cardano", "ADA");
        System.out.println("✓ Criptomonedas agregadas: BTC, ETH, ADA\n");

        // ===========================================================
        // CASO 2: Registrar operaciones de Bitcoin
        // ===========================================================
        System.out.println("--- Operaciones de Bitcoin ---");

        // Compra 1: 0.5 BTC a $45,000 el lunes a las 9 AM
        miWallet.registrarCompra("BTC", 0.5, 45000, "Lunes", 9);
        System.out.println("Compra 1: 0.5 BTC a $45,000 (Lunes 9:00)");

        // Compra 2: 0.3 BTC a $44,000 el miércoles a las 14:00 PM
        miWallet.registrarCompra("BTC", 0.3, 44000, "Miércoles", 14);
        System.out.println("Compra 2: 0.3 BTC a $44,000 (Miércoles 14:00)");

        // Venta 1: 0.2 BTC a $52,000 el sábado a las 22:00 (noche, fin de semana)
        miWallet.registrarVenta("BTC", 0.2, 52000, "Sábado", 22);
        System.out.println("Venta 1: 0.2 BTC a $52,000 (Sábado 22:00)");

        // Compra 3: 0.1 BTC a $46,000 el viernes a las 10 AM
        miWallet.registrarCompra("BTC", 0.1, 46000, "Viernes", 10);
        System.out.println("Compra 3: 0.1 BTC a $46,000 (Viernes 10:00)\n");

        // ===========================================================
        // CASO 3: Registrar operaciones de Ethereum
        // ===========================================================
        System.out.println("--- Operaciones de Ethereum ---");

        // Compra 1: 3.0 ETH a $3,000 el martes a las 8 AM
        miWallet.registrarCompra("ETH", 3.0, 3000, "Martes", 8);
        System.out.println("Compra 1: 3.0 ETH a $3,000 (Martes 8:00)");

        // Compra 2: 2.0 ETH a $2,900 el jueves a las 15:00
        miWallet.registrarCompra("ETH", 2.0, 2900, "Jueves", 15);
        System.out.println("Compra 2: 2.0 ETH a $2,900 (Jueves 15:00)");

        // Venta 1: 1.5 ETH a $3,400 el domingo a las 20:00
        miWallet.registrarVenta("ETH", 1.5, 3400, "Domingo", 20);
        System.out.println("Venta 1: 1.5 ETH a $3,400 (Domingo 20:00)\n");

        // ===========================================================
        // CASO 4: Registrar operaciones de Cardano (solo compras)
        // ===========================================================
        System.out.println("--- Operaciones de Cardano (HODL) ---");

        // Compra 1: 1000 ADA a $0.50 el lunes a las 11 AM
        miWallet.registrarCompra("ADA", 1000, 0.50, "Lunes", 11);
        System.out.println("Compra 1: 1000 ADA a $0.50 (Lunes 11:00)");

        // Compra 2: 500 ADA a $0.48 el miércoles a las 16:00
        miWallet.registrarCompra("ADA", 500, 0.48, "Miércoles", 16);
        System.out.println("Compra 2: 500 ADA a $0.48 (Miércoles 16:00)");
        System.out.println("(Sin ventas - estrategia HODL)\n");

        // ===========================================================
        // CASO 5: Analizar Bitcoin
        // ===========================================================
        System.out.println("=== ANÁLISIS DE BITCOIN ===");
        Criptomoneda bitcoin = miWallet.buscarCriptomoneda("BTC");

        if (bitcoin != null) {
            System.out.println("Cantidad comprada: " + bitcoin.getCantidadComprada() + " BTC");
            System.out.println("Cantidad vendida: " + bitcoin.getCantidadVendida() + " BTC");
            System.out.println("Cantidad actual: " + bitcoin.getCantidadActual() + " BTC");
            System.out.println("Dinero invertido: $" + bitcoin.getDineroInvertido());
            System.out.println("Dinero recuperado: $" + bitcoin.getDineroRecuperado());
            System.out.println("Precio promedio compra: $" + bitcoin.getPrecioPromedioCompra());
            System.out.println("Precio promedio venta: $" + bitcoin.getPrecioPromedioVenta());
            System.out.println("Ganancia realizada: $" + bitcoin.getGananciaRealizada());
            System.out.println("Rentabilidad: " + bitcoin.getRentabilidadPorcentaje() + "%");
            System.out.println("Comisiones totales: $" + bitcoin.getComisionesTotales());
            System.out.println("Estado: " + bitcoin.getEstado());

            // Análisis con precio actual del mercado
            double precioActualBTC = 48000; // Usuario consulta en exchange
            System.out.println("\n--- Análisis con Precio Actual: $" + precioActualBTC + " ---");
            System.out.println("Ganancia no realizada: $" + bitcoin.getGananciaNoRealizada(precioActualBTC));
            System.out.println("Precio break-even: $" + bitcoin.getPrecioBreakEven());
            System.out.println();
        }

        // ===========================================================
        // CASO 6: Análisis del Portafolio Completo
        // ===========================================================
        System.out.println("=== ANÁLISIS DEL PORTAFOLIO COMPLETO ===");
        System.out.println("Valor total invertido: $" + miWallet.calcularValorTotalInvertido());
        System.out.println("Valor total recuperado: $" + miWallet.calcularValorTotalRecuperado());
        System.out.println("Ganancia total: $" + miWallet.calcularGananciaTotalPortafolio());
        System.out.println("Comisiones totales: $" + miWallet.calcularComisionesTotalesPortafolio());
        System.out.println("% Comisiones sobre ganancias: " +
                miWallet.calcularPorcentajeComisionesSobreGanancias() + "%");
        System.out.println("Total de operaciones: " + miWallet.contarTotalOperaciones());
        System.out.println("Total de compras: " + miWallet.contarOperacionesPorTipo("Compra"));
        System.out.println("Total de ventas: " + miWallet.contarOperacionesPorTipo("Venta"));

        // Mejores y peores inversiones
        Criptomoneda mejor = miWallet.obtenerCriptoConMejorRentabilidad();
        if (mejor != null) {
            System.out.println("\nMejor inversión: " + mejor.getNombre() +
                    " (" + mejor.getRentabilidadPorcentaje() + "%)");
        }

        Criptomoneda peor = miWallet.obtenerCriptoConPeorRentabilidad();
        if (peor != null) {
            System.out.println("Peor inversión: " + peor.getNombre() +
                    " (" + peor.getRentabilidadPorcentaje() + "%)");
        }

        // Patrones de trading
        System.out.println("\n--- Patrones de Trading ---");
        System.out.println("Día más operado: " + miWallet.obtenerDiaMasOperado());
        System.out.println("Período más operado: " + miWallet.obtenerPeriodoMasOperado());
        System.out.println("Días operados: " + miWallet.obtenerDiasOperados());

        // ===========================================================
        // CASO 7: Reporte Completo
        // ===========================================================
        System.out.println("\n=== REPORTE COMPLETO ===");
        System.out.println(miWallet.generarReporteCompleto());
    }
}
