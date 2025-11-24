package edu.eam.ingesoft.fundamentos.criptomonedas;

import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Operacion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Operacion
 */
public class OperacionTest {

    private Operacion operacion;

    @BeforeEach
    public void setUp() {
        operacion = new Operacion();
    }

    // ==================== PRUEBAS DE PERÍODO ====================

    @Test
    public void testGetPeriodoManana() {
        operacion.setHora(9);
        assertEquals("Mañana", operacion.getPeriodo(),
                "Hora 9 debe clasificarse como Mañana");
    }

    @Test
    public void testGetPeriodoTarde() {
        operacion.setHora(14);
        assertEquals("Tarde", operacion.getPeriodo(),
                "Hora 14 debe clasificarse como Tarde");
    }

    @Test
    public void testGetPeriodoNoche() {
        operacion.setHora(22);
        assertEquals("Noche", operacion.getPeriodo(),
                "Hora 22 debe clasificarse como Noche");
    }

    @Test
    public void testGetPeriodoLimiteManana() {
        operacion.setHora(11);
        assertEquals("Mañana", operacion.getPeriodo(),
                "Hora 11 debe clasificarse como Mañana (límite)");
    }

    @Test
    public void testGetPeriodoLimiteTarde() {
        operacion.setHora(17);
        assertEquals("Tarde", operacion.getPeriodo(),
                "Hora 17 debe clasificarse como Tarde (límite)");
    }

    @Test
    public void testGetPeriodoMadrugada() {
        operacion.setHora(3);
        assertEquals("Noche", operacion.getPeriodo(),
                "Hora 3 (madrugada) debe clasificarse como Noche");
    }

    // ==================== PRUEBAS DE MONTO ====================

    @Test
    public void testGetMontoOperacion() {
        operacion.setCantidad(0.5);
        operacion.setPrecioUnitario(45000);

        double resultado = operacion.getMontoOperacion();

        // 0.5 × 45000 = 22500
        assertEquals(22500.0, resultado, 0.01,
                "0.5 BTC a $45,000 debe dar $22,500");
    }

    @Test
    public void testGetMontoOperacionGrande() {
        operacion.setCantidad(3.0);
        operacion.setPrecioUnitario(3000);

        double resultado = operacion.getMontoOperacion();

        // 3.0 × 3000 = 9000
        assertEquals(9000.0, resultado, 0.01,
                "3.0 ETH a $3,000 debe dar $9,000");
    }

    // ==================== PRUEBAS DE COMISIÓN PORCENTAJE ====================

    @Test
    public void testGetComisionPorcentajeLunesMañana() {
        operacion.setDia("Lunes");
        operacion.setHora(9);

        double resultado = operacion.getComisionPorcentaje();

        // Base Lunes: 0.5%, Ajuste Mañana: 0.0% = 0.5%
        assertEquals(0.5, resultado, 0.01,
                "Lunes en la mañana debe tener 0.5% de comisión");
    }

    @Test
    public void testGetComisionPorcentajeSabadoNoche() {
        operacion.setDia("Sábado");
        operacion.setHora(22);

        double resultado = operacion.getComisionPorcentaje();

        // Base Sábado: 0.8%, Ajuste Noche: 0.5% = 1.3%
        assertEquals(1.3, resultado, 0.01,
                "Sábado en la noche debe tener 1.3% de comisión");
    }

    @Test
    public void testGetComisionPorcentajeDomingoTarde() {
        operacion.setDia("Domingo");
        operacion.setHora(14);

        double resultado = operacion.getComisionPorcentaje();

        // Base Domingo: 1.0%, Ajuste Tarde: 0.2% = 1.2%
        assertEquals(1.2, resultado, 0.01,
                "Domingo en la tarde debe tener 1.2% de comisión");
    }

    @Test
    public void testGetComisionPorcentajeMiercolesTarde() {
        operacion.setDia("Miércoles");
        operacion.setHora(15);

        double resultado = operacion.getComisionPorcentaje();

        // Base Miércoles: 0.5%, Ajuste Tarde: 0.2% = 0.7%
        assertEquals(0.7, resultado, 0.01,
                "Miércoles en la tarde debe tener 0.7% de comisión");
    }

    // ==================== PRUEBAS DE COMISIÓN EN DÓLARES ====================

    @Test
    public void testGetComisionDolares() {
        operacion.setCantidad(0.5);
        operacion.setPrecioUnitario(45000);
        operacion.setDia("Sábado");
        operacion.setHora(22);

        double resultado = operacion.getComisionDolares();

        // Monto: 22500, Comisión: 1.3%
        // 22500 × 0.013 = 292.5
        assertEquals(292.5, resultado, 0.01,
                "Comisión debe ser $292.50");
    }

    @Test
    public void testGetComisionDolaresComisionMinima() {
        operacion.setCantidad(0.5);
        operacion.setPrecioUnitario(45000);
        operacion.setDia("Lunes");
        operacion.setHora(9);

        double resultado = operacion.getComisionDolares();

        // Monto: 22500, Comisión: 0.5%
        // 22500 × 0.005 = 112.5
        assertEquals(112.5, resultado, 0.01,
                "Comisión mínima debe ser $112.50");
    }

    // ==================== PRUEBAS DE COSTO TOTAL ====================

    @Test
    public void testGetCostoTotalCompra() {
        operacion.setTipo("Compra");
        operacion.setCantidad(0.5);
        operacion.setPrecioUnitario(45000);
        operacion.setDia("Lunes");
        operacion.setHora(9);

        double resultado = operacion.getCostoTotal();

        // Monto: 22500, Comisión: 112.5
        // Total: 22612.5
        assertEquals(22612.5, resultado, 0.01,
                "Costo total de compra debe incluir comisión");
    }

    @Test
    public void testGetCostoTotalVenta() {
        operacion.setTipo("Venta");
        operacion.setCantidad(0.5);
        operacion.setPrecioUnitario(45000);
        operacion.setDia("Lunes");
        operacion.setHora(9);

        double resultado = operacion.getCostoTotal();

        assertEquals(0.0, resultado, 0.01,
                "Costo total de venta debe ser 0");
    }

    // ==================== PRUEBAS DE INGRESO NETO ====================

    @Test
    public void testGetIngresoNetoVenta() {
        operacion.setTipo("Venta");
        operacion.setCantidad(0.3);
        operacion.setPrecioUnitario(52000);
        operacion.setDia("Sábado");
        operacion.setHora(22);

        double resultado = operacion.getIngresoNeto();

        // Monto: 15600, Comisión: 1.3% = 202.8
        // Ingreso neto: 15600 - 202.8 = 15397.2
        assertEquals(15397.2, resultado, 0.01,
                "Ingreso neto debe restar la comisión");
    }

    @Test
    public void testGetIngresoNetoCompra() {
        operacion.setTipo("Compra");
        operacion.setCantidad(0.3);
        operacion.setPrecioUnitario(52000);
        operacion.setDia("Lunes");
        operacion.setHora(9);

        double resultado = operacion.getIngresoNeto();

        assertEquals(0.0, resultado, 0.01,
                "Ingreso neto de compra debe ser 0");
    }
}
