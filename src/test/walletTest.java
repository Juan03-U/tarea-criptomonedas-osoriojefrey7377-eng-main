
    package edu.eam.ingesoft.fundamentos.criptomonedas;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Criptomoneda;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Operacion;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Wallet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

/**
 * Pruebas unitarias para la clase Wallet
 */
   public class WalletTest {

   private Wallet wallet;
    @BeforeEach
    public void setUp() {
        wallet = new Wallet("Juan Pérez");
        // Agregar Bitcoin con operaciones
        wallet.agregarCriptomoneda("Bitcoin", "BTC");
        wallet.registrarCompra("BTC", 0.5, 45000, "Lunes", 9);
        wallet.registrarCompra("BTC", 0.3, 44000, "Miércoles", 14);
      wallet.registrarVenta("BTC", 0.2, 52000, "Sábado", 22);
        // Agregar Ethereum con operaciones
        wallet.agregarCriptomoneda("Ethereum", "ETH");
        wallet.registrarCompra("ETH", 2.0, 3000, "Martes", 10);
        wallet.registrarVenta("ETH", 1.0, 3500, "Jueves", 15);
        // Agregar Cardano solo con compras (sin ventas)
        wallet.agregarCriptomoneda("Cardano", "ADA");
        wallet.registrarCompra("ADA", 1000, 0.50, "Viernes", 8);
    }
    @Test
    public void testConstructorVacio() {
        Wallet walletVacio = new Wallet();
        assertNotNull(walletVacio.getCriptomonedas(),
                "La lista de criptomonedas no debe ser null");
        assertTrue(walletVacio.getCriptomonedas().isEmpty(),
                "La lista de criptomonedas debe estar vacía");
    }
    @Test
    public void testConstructorConNombre() {
        Wallet walletNuevo = new Wallet("María García");

        assertEquals("María García", walletNuevo.getNombreDueno(),
                "El nombre del dueño debe coincidir");
        assertNotNull(walletNuevo.getCriptomonedas(),
                "La lista de criptomonedas no debe ser null");
    }
    @Test
    public void testAgregarCriptomoneda() {
     wallet.agregarCriptomoneda("Solana", "SOL");
        assertTrue(wallet.existeCriptomoneda("SOL"),
                "Debe existir la criptomoneda agregada");
    }

    @Test
    public void testAgregarCriptomonedaDuplicada() {
        int cantidadAntes = wallet.getCriptomonedas().size();
        wallet.agregarCriptomoneda("Bitcoin", "BTC");
        int cantidadDespues = wallet.getCriptomonedas().size();

        assertEquals(cantidadAntes, cantidadDespues,
                "No debe agregar criptomonedas duplicadas");
    }


    @Test
    public void testBuscarCriptomonedaExistente() {
        Criptomoneda resultado = wallet.buscarCriptomoneda("BTC");

        assertNotNull(resultado,
                "Debe encontrar la criptomoneda");
        assertEquals("Bitcoin", resultado.getNombre(),
                "El nombre debe coincidir");
    }

    @Test
    public void testBuscarCriptomonedaNoExistente() {
      Criptomoneda resultado = wallet.buscarCriptomoneda("XRP");

        assertNull(resultado,
                "Debe retornar null si no existe");
    }

    @Test
    public void testExisteCriptomoneda() {
        assertTrue(wallet.existeCriptomoneda("BTC"),
                "BTC debe existir");
        assertTrue(wallet.existeCriptomoneda("ETH"),
                "ETH debe existir");
        assertFalse(wallet.existeCriptomoneda("DOGE"),
                "DOGE no debe existir");
    }

  
    @Test
    public void testRegistrarCompra() {
        wallet.registrarCompra("BTC", 0.1, 46000, "Domingo", 20);
        Criptomoneda btc = wallet.buscarCriptomoneda("BTC");

        assertEquals(4, btc.getOperaciones().size(),
                "Debe tener 4 operaciones después de agregar una compra");
    }
    @Test
    public void testRegistrarCompraEnCriptoNoExistente() {
        wallet.registrarCompra("DOGE", 100, 0.10, "Lunes", 9);

        assertFalse(wallet.existeCriptomoneda("DOGE"),
                "No debe crear la criptomoneda automáticamente");
    }


    @Test
    public void testRegistrarVenta() {
        wallet.registrarVenta("ETH", 0.5, 3600, "Viernes", 16);
        Criptomoneda eth = wallet.buscarCriptomoneda("ETH");

        assertEquals(3, eth.getOperaciones().size(),
                "Debe tener 3 operaciones después de agregar una venta");
    }

    // ==================== PRUEBAS DE VALOR TOTAL INVERTIDO (REQ-32) ====================

    @Test
    public void testCalcularValorTotalInvertido() {
        double resultado = wallet.calcularValorTotalInvertido();

        // BTC: (0.5 * 45000) + (0.3 * 44000) = 22500 + 13200 = 35700
        // ETH: 2.0 * 3000 = 6000
        // ADA: 1000 * 0.50 = 500
        // Total: 35700 + 6000 + 500 = 42200
        assertEquals(42200.0, resultado, 0.01,
                "El valor total invertido debe ser correcto");
    }

    // ==================== PRUEBAS DE VALOR TOTAL RECUPERADO (REQ-33) ====================

    @Test
    public void testCalcularValorTotalRecuperado() {
        double resultado = wallet.calcularValorTotalRecuperado();

        // BTC: 0.2 * 52000 = 10400
        // ETH: 1.0 * 3500 = 3500
        // ADA: 0 (sin ventas)
        // Total: 10400 + 3500 = 13900
        assertEquals(13900.0, resultado, 0.01,
                "El valor total recuperado debe ser correcto");
    }

   // ==================== PRUEBAS DE GANANCIA TOTAL (REQ-34) ====================

    @Test
    public void testCalcularGananciaTotalPortafolio() {
        double resultado = wallet.calcularGananciaTotalPortafolio();

        // Solo considera criptos con ventas (BTC y ETH)
        assertTrue(resultado > 0,
                "La ganancia total debe ser positiva en este escenario");
    }
    // ==================== PRUEBAS DE COMISIONES TOTALES (REQ-35) ====================

    @Test
    public void testCalcularComisionesTotalesPortafolio() {
        double resultado = wallet.calcularComisionesTotalesPortafolio();

        assertTrue(resultado > 0,
                "Las comisiones totales deben ser positivas");
    }

    // ==================== PRUEBAS DE PORCENTAJE COMISIONES (REQ-36) ====================

    @Test
    public void testCalcularPorcentajeComisionesSobreGanancias() {
        double resultado = wallet.calcularPorcentajeComisionesSobreGanancias();

        assertTrue(resultado > 0,
                "El porcentaje de comisiones debe ser positivo");
  }

    @Test
    public void testCalcularPorcentajeComisionesSinGanancias() {
        Wallet walletSinGanancias = new Wallet("Test");
        walletSinGanancias.agregarCriptomoneda("Bitcoin", "BTC");
        walletSinGanancias.registrarCompra("BTC", 1.0, 50000, "Lunes", 9);
        double resultado = walletSinGanancias.calcularPorcentajeComisionesSobreGanancias();
        assertEquals(0, resultado, 0.001,
                "Sin ganancias debe retornar 0");
    }
    // ==================== PRUEBAS DE MEJOR RENTABILIDAD (REQ-37) ====================​
    @Test
    public void testObtenerCriptoConMejorRentabilidad() {
        Criptomoneda resultado = wallet.obtenerCriptoConMejorRentabilidad();

        assertNotNull(resultado,
                "Debe encontrar una criptomoneda");
        assertTrue(resultado.tieneVentas(),
                "La criptomoneda debe tener ventas");
    }
    @Test
    public void testObtenerCriptoConMejorRentabilidadSinVentas() {
        Wallet walletSinVentas = new Wallet("Test");
        walletSinVentas.agregarCriptomoneda("Bitcoin", "BTC");
        walletSinVentas.registrarCompra("BTC", 1.0, 50000, "Lunes", 9);
        Criptomoneda resultado = walletSinVentas.obtenerCriptoConMejorRentabilidad();

        assertNull(resultado,
                "Sin criptos con ventas debe retornar null");
    }
    // ==================== PRUEBAS DE PEOR RENTABILIDAD (REQ-38) ====================

    @Test
    public void testObtenerCriptoConPeorRentabilidad() {
        Criptomoneda resultado = wallet.obtenerCriptoConPeorRentabilidad();
        assertNotNull(resultado,
                "Debe encontrar una criptomoneda");
        assertTrue(resultado.tieneVentas(),
                "La criptomoneda debe tener ventas");
    }

    // ==================== PRUEBAS DE CRIPTOS CON GANANCIAS (REQ-39) ====================​
    @Test
    public void testObtenerCriptosConGanancias() {
        ArrayList<Criptomoneda> resultado = wallet.obtenerCriptosConGanancias();

        assertFalse(resultado.isEmpty(),
                "Debe haber criptos con ganancias");
        for (Criptomoneda cripto : resultado) {
            assertTrue(cripto.getGananciaRealizada() > 0,
                    "Todas las criptos deben tener ganancia positiva");
        }
    }
    // ==================== PRUEBAS DE CRIPTOS CON PÉRDIDAS (REQ-40) ====================

    @Test
    public void testObtenerCriptosConPerdidas() {
        // Agregar una cripto con pérdida
        wallet.agregarCriptomoneda("Dogecoin", "DOGE");
        wallet.registrarCompra("DOGE", 1000, 0.30, "Lunes", 9);        wallet.registrarVenta("DOGE", 500, 0.20, "Martes", 10);
        ArrayList<Criptomoneda> resultado = wallet.obtenerCriptosConPerdidas();
        assertFalse(resultado.isEmpty(),
                "Debe haber criptos con pérdidas");
        for (Criptomoneda cripto : resultado) {
            assertTrue(cripto.getGananciaRealizada() < 0,
                    "Todas las criptos deben tener pérdida");
        }
    }

    // ==================== PRUEBAS DE CRIPTOS SIN VENTAS (REQ-41) ====================​
    @Test
    public void testObtenerCriptosSinVentas() {
        ArrayList<Criptomoneda> resultado = wallet.obtenerCriptosSinVentas();
        assertEquals(1, resultado.size(),
                "Solo ADA está sin ventas");
        assertEquals("ADA", resultado.get(0).getSimbolo(),
                "La cripto sin ventas debe ser ADA");
    }

    // ==================== PRUEBAS DE CRIPTO MÁS OPERADA (REQ-42) ====================​
    @Test
    public void testObtenerCriptoConMasOperaciones() {
        Criptomoneda resultado = wallet.obtenerCriptoConMasOperaciones();

        assertNotNull(resultado,
                "Debe encontrar una criptomoneda");
        assertEquals("BTC", resultado.getSimbolo(),
                "BTC tiene más operaciones (3)");
    }
    @Test
    public void testObtenerCriptoConMasOperacionesWalletVacio() {
        Wallet walletVacio = new Wallet("Test");

        Criptomoneda resultado = walletVacio.obtenerCriptoConMasOperaciones();
        assertNull(resultado,
                "Wallet vacío debe retornar null");
    }

    // ==================== PRUEBAS DE CONTAR OPERACIONES (REQ-43) ====================​
    @Test
    public void testContarTotalOperaciones() {
        int resultado = wallet.contarTotalOperaciones();

        // BTC: 3, ETH: 2, ADA: 1 = 6
        assertEquals(6, resultado,
                "Debe contar todas las operaciones");
    }
    // ==================== PRUEBAS DE CONTAR POR TIPO (REQ-44) ====================

    @Test
    public void testContarOperacionesPorTipo() {
        int compras = wallet.contarOperacionesPorTipo("Compra");
        int ventas = wallet.contarOperacionesPorTipo("Venta");
        // Compras: BTC(2) + ETH(1) + ADA(1) = 4
        assertEquals(4, compras,
                "Debe contar 4 compras");
        // Ventas: BTC(1) + ETH(1) = 2
        assertEquals(2, ventas,
                "Debe contar 2 ventas");
    }

    // ==================== PRUEBAS DE OPERACIONES POR DÍA (REQ-45) ====================​
    @Test
    public void testObtenerOperacionesPorDia() {
        ArrayList<Operacion> resultado = wallet.obtenerOperacionesPorDia("Lunes");

        assertEquals(1, resultado.size(),
                "Debe haber 1 operación el lunes");   
    }
    @Test
    public void testObtenerOperacionesPorDiaSinOperaciones() {
        ArrayList<Operacion> resultado = wallet.obtenerOperacionesPorDia("Domingo");

        assertTrue(resultado.isEmpty(),
                "No debe haber operaciones el domingo");
    }

    // ==================== PRUEBAS DE OPERACIONES POR PERÍODO (REQ-46) ====================​
    @Test
    public void testObtenerOperacionesPorPeriodo() {
        ArrayList<Operacion> manana = wallet.obtenerOperacionesPorPeriodo("Mañana");
        ArrayList<Operacion> tarde = wallet.obtenerOperacionesPorPeriodo("Tarde");

        assertFalse(manana.isEmpty(),
                "Debe haber operaciones en la mañana");
        assertFalse(tarde.isEmpty(),
                "Debe haber operaciones en la tarde");
    }
    // ==================== PRUEBAS DE OPERACIÓN MÁS GRANDE (REQ-47) ====================

    @Test
    public void testObtenerOperacionMasGrande() {
        Operacion resultado = wallet.obtenerOperacionMasGrande();
        assertNotNull(resultado,
                "Debe encontrar una operación");
        // La compra de BTC de 0.5 a 45000 = 22500 es la más grande
        assertEquals(22500.0, resultado.getMontoOperacion(), 0.01,
                "La operación más grande debe ser la compra de BTC");
    }

    @Test
    public void testObtenerOperacionMasGrandeWalletVacio() {
        Wallet walletVacio = new Wallet("Test");

        Operacion resultado = walletVacio.obtenerOperacionMasGrande();
        assertNull(resultado,
                "Wallet vacío debe retornar null");
    }

    // ==================== PRUEBAS DE COMISIÓN ALTA (REQ-48) ====================​
    @Test
    public void testObtenerOperacionesConComisionAlta() {
        ArrayList<Operacion> resultado = wallet.obtenerOperacionesConComisionAlta();

        for (Operacion op : resultado) {
            assertTrue(op.getComisionPorcentaje() > 1.0,
                    "Todas las operaciones deben tener comisión > 1%");
        }
    }
    // ==================== PRUEBAS DE DÍA MÁS OPERADO (REQ-49) ====================

    @Test
    public void testObtenerDiaMasOperado() {
        String resultado = wallet.obtenerDiaMasOperado();
        assertNotNull(resultado,
                "Debe retornar un día");
        // Todos los días tienen 1 operación excepto que alguno tenga más
        assertTrue(resultado.length() > 0,
                "El día debe tener un nombre válido");
    }

    // ==================== PRUEBAS DE PERÍODO MÁS OPERADO (REQ-50) ====================

    @Test
    public void testObtenerPeriodoMasOperado() {
        String resultado = wallet.obtenerPeriodoMasOperado();

        assertNotNull(resultado,
                "Debe retornar un período");
        assertTrue(resultado.equals("Mañana") || resultado.equals("Tarde") || resultado.equals("Noche"),
                "El período debe ser válido");
    }

    // ==================== PRUEBAS DE DÍAS OPERADOS (REQ-51) ====================

    @Test
    public void testObtenerDiasOperados() {
        ArrayList<String> resultado = wallet.obtenerDiasOperados();

        assertFalse(resultado.isEmpty(),
                "Debe haber días operados");
        assertTrue(resultado.contains("Lunes"),
                "Lunes debe estar en la lista");
        assertTrue(resultado.contains("Martes"),
                "Martes debe estar en la lista");
    }

    @Test
    public void testObtenerDiasOperadosSinDuplicados() {
        // Agregar otra operación el lunes
        wallet.registrarCompra("BTC", 0.1, 47000, "Lunes", 11);

        ArrayList<String> resultado = wallet.obtenerDiasOperados();

        // Contar cuántas veces aparece "Lunes"
        int contadorLunes = 0;
        for (String dia : resultado) {
            if (dia.equals("Lunes")) {
                contadorLunes++;
            }
        }

        assertEquals(1, contadorLunes,
                "Lunes no debe aparecer duplicado");
    }

    // ==================== PRUEBAS DE REPORTE (REQ-52) ====================

    @Test
    public void testGenerarReporteCompleto() {
        String resultado = wallet.generarReporteCompleto();

        assertNotNull(resultado,
                "El reporte no debe ser null");
        assertTrue(resultado.contains("Juan Pérez"),
                "El reporte debe contener el nombre del dueño");
        assertTrue(resultado.contains("BITCOIN"),
                "El reporte debe contener Bitcoin");
        assertTrue(resultado.contains("ETHEREUM"),
                "El reporte debe contener Ethereum");
        assertTrue(resultado.contains("RESUMEN GENERAL"),
                "El reporte debe contener el resumen general");
    }

    // ==================== PRUEBAS DE GETTERS Y SETTERS ====================

    @Test
    public void testSetNombreDueno() {
        wallet.setNombreDueno("Carlos López");

        assertEquals("Carlos López", wallet.getNombreDueno(),
                "El nombre debe actualizarse");
 }

    @Test
    public void testGetCriptomonedas() {
        ArrayList<Criptomoneda> resultado = wallet.getCriptomonedas();

        assertNotNull(resultado,
                "La lista no debe ser null");
        assertEquals(3, resultado.size(),
                "Debe haber 3 criptomonedas");
    }
}
