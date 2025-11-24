package edu.eam.ingesoft.fundamentos.criptomonedas;

import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Criptomoneda;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Operacion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

/**
 * Pruebas unitarias para la clase Criptomoneda
 */
public class CriptomonedaTest {

    private Criptomoneda cripto;

    @BeforeEach
    public void setUp() {
        cripto = new Criptomoneda("Bitcoin", "BTC");

        // Escenario inicial: varias operaciones
        cripto.agregarOperacion("Compra", 0.5, 45000, "Lunes", 9);
        cripto.agregarOperacion("Compra", 0.3, 44000, "Miércoles", 14);
        cripto.agregarOperacion("Venta", 0.2, 52000, "Sábado", 22);
        cripto.agregarOperacion("Compra", 0.1, 46000, "Viernes", 10);
    }

    // ==================== PRUEBAS DE CANTIDAD ====================

    @Test
    public void testGetCantidadComprada() {
        double resultado = cripto.getCantidadComprada();

        // 0.5 + 0.3 + 0.1 = 0.9
        assertEquals(0.9, resultado, 0.0001,
                "Debe sumar todas las compras");
    }

    @Test
    public void testGetCantidadVendida() {
        double resultado = cripto.getCantidadVendida();

        // Solo 0.2
        assertEquals(0.2, resultado, 0.0001,
                "Debe sumar todas las ventas");
    }

    @Test
    public void testGetCantidadActual() {
        double resultado = cripto.getCantidadActual();

        // 0.9 - 0.2 = 0.7
        assertEquals(0.7, resultado, 0.0001,
                "Cantidad actual = comprado - vendido");
    }

    // ==================== PRUEBAS DE DINERO ====================

    @Test
    public void testGetDineroInvertido() {
        double resultado = cripto.getDineroInvertido();

        // (0.5 × 45000) + (0.3 × 44000) + (0.1 × 46000)
        // = 22500 + 13200 + 4600 = 40300
        assertEquals(40300.0, resultado, 0.01,
                "Debe sumar el monto de todas las compras");
    }

    @Test
    public void testGetDineroRecuperado() {
        double resultado = cripto.getDineroRecuperado();

        // 0.2 × 52000 = 10400
        assertEquals(10400.0, resultado, 0.01,
                "Debe sumar el monto de todas las ventas");
    }

    // ==================== PRUEBAS DE COMISIONES ====================

    @Test
    public void testGetComisionesTotales() {
        double resultado = cripto.getComisionesTotales();

        // Debe sumar las comisiones de TODAS las operaciones
        // Este valor depende de tu implementación correcta
        assertTrue(resultado > 0,
                "Las comisiones totales deben ser positivas");
    }

    // ==================== PRUEBAS DE PRECIOS PROMEDIO ====================

    @Test
    public void testGetPrecioPromedioCompra() {
        double resultado = cripto.getPrecioPromedioCompra();

        // 40300 / 0.9 = 44777.78
        assertEquals(44777.78, resultado, 0.01,
                "Precio promedio debe ser dinero/cantidad");
    }

    @Test
    public void testGetPrecioPromedioVenta() {
        double resultado = cripto.getPrecioPromedioVenta();

        // 10400 / 0.2 = 52000
        assertEquals(52000.0, resultado, 0.01,
                "Precio promedio venta debe calcular correctamente");
    }

    // ==================== PRUEBAS DE GANANCIA ====================

    @Test
    public void testGetGananciaRealizada() {
        double resultado = cripto.getGananciaRealizada();

        // Recuperado: 10400
        // Costo de lo vendido: 0.2 × 44777.78 = 8955.56
        // Ganancia: 10400 - 8955.56 = 1444.44
        assertEquals(1444.44, resultado, 1.0,
                "Ganancia realizada debe calcular correctamente");
    }

    @Test
    public void testGetRentabilidadPorcentaje() {
        double resultado = cripto.getRentabilidadPorcentaje();

        // ((52000 - 44777.78) / 44777.78) × 100 = 16.13%
        assertEquals(16.13, resultado, 0.5,
                "Rentabilidad debe estar alrededor del 16%");
    }

    // ==================== PRUEBAS DE ESTADO ====================

    @Test
    public void testTieneVentas() {
        boolean resultado = cripto.tieneVentas();

        assertTrue(resultado,
                "Debe detectar que hay ventas");
    }

    @Test
    public void testTieneVentasSinVentas() {
        Criptomoneda nueva = new Criptomoneda("Cardano", "ADA");
        nueva.agregarOperacion("Compra", 1000, 0.50, "Lunes", 9);

        boolean resultado = nueva.tieneVentas();

        assertFalse(resultado,
                "No debe encontrar ventas");
    }

    @Test
    public void testGetEstado() {
        String resultado = cripto.getEstado();

        assertEquals("Ganancia", resultado,
                "Con ventas y ganancia positiva debe ser 'Ganancia'");
    }

    @Test
    public void testGetEstadoSinVentas() {
        Criptomoneda nueva = new Criptomoneda("Cardano", "ADA");
        nueva.agregarOperacion("Compra", 1000, 0.50, "Lunes", 9);

        String resultado = nueva.getEstado();

        assertEquals("Sin ventas", resultado,
                "Sin ventas debe retornar 'Sin ventas'");
    }

    // ==================== PRUEBAS DE FILTRADO ====================

    @Test
    public void testObtenerOperacionesPorTipo() {
        ArrayList<Operacion> compras = cripto.obtenerOperacionesPorTipo("Compra");

        assertEquals(3, compras.size(),
                "Debe retornar 3 compras");
    }

    @Test
    public void testObtenerOperacionesPorDia() {
        ArrayList<Operacion> operaciones = cripto.obtenerOperacionesPorDia("Lunes");

        assertEquals(1, operaciones.size(),
                "Debe encontrar 1 operación del lunes");
    }

    // ==================== PRUEBAS DE GANANCIA NO REALIZADA ====================

    @Test
    public void testGetGananciaNoRealizadaConGanancia() {
        double precioActual = 48000;
        double resultado = cripto.getGananciaNoRealizada(precioActual);

        // Cantidad actual: 0.7
        // Costo: 0.7 × 44777.78 = 31344.45
        // Valor actual: 0.7 × 48000 = 33600
        // Ganancia: 33600 - 31344.45 = 2255.55
        assertEquals(2255.55, resultado, 1.0,
                "Ganancia no realizada debe calcular correctamente");
    }

    @Test
    public void testGetGananciaNoRealizadaConPerdida() {
        double precioActual = 42000;
        double resultado = cripto.getGananciaNoRealizada(precioActual);

        // Valor actual: 0.7 × 42000 = 29400
        // Costo: 31344.45
        // Pérdida: 29400 - 31344.45 = -1944.45
        assertTrue(resultado < 0,
                "Con precio bajo debe dar ganancia negativa (pérdida)");
    }

    // ==================== PRUEBAS DE BREAK-EVEN ====================

    @Test
    public void testGetPrecioBreakEven() {
        double resultado = cripto.getPrecioBreakEven();

        // Cantidad: 0.7
        // Costo pagado: 0.7 × 44777.78 = 31344.44
        // Factor de ajuste: 1 - 0.005 = 0.995
        // Break-even: 31344.44 / (0.7 × 0.995) = 45002.79
        assertEquals(45002.79, resultado, 1.0,
                "Precio break-even debe calcular correctamente");
    }

    // ==================== PRUEBAS DE BÚSQUEDA ====================

    @Test
    public void testObtenerComisionMasAlta() {
        Operacion resultado = cripto.obtenerComisionMasAlta();

        assertNotNull(resultado,
                "Debe encontrar una operación");
        assertEquals("Venta", resultado.getTipo(),
                "La venta del sábado de noche debe tener la comisión más alta");
    }

    @Test
    public void testObtenerComisionMasBaja() {
        Operacion resultado = cripto.obtenerComisionMasBaja();

        assertNotNull(resultado,
                "Debe encontrar una operación");
        // La comisión más baja debe ser de día de semana en la mañana
        assertTrue(resultado.getComisionPorcentaje() < 1.0,
                "Debe tener comisión baja");
    }
}
