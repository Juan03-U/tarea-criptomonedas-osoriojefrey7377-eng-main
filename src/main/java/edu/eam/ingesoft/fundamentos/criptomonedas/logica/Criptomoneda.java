package edu.eam.ingesoft.fundamentos.criptomonedas.logica;

import java.util.ArrayList;

/**
 * Clase que representa una criptomoneda y su historial de operaciones.
 *
 * Gestiona todas las operaciones de compra y venta de una criptomoneda específica
 * y calcula métricas de rendimiento.
 */
public class Criptomoneda {

    private String nombre;                      // Nombre completo (ej: "Bitcoin")
    private String simbolo;                     // Identificador único (ej: "BTC")
    private ArrayList<Operacion> operaciones;   // Historial de transacciones

    /**
     * Constructor vacío
     */
    public Criptomoneda() {
        this.operaciones = new ArrayList<>();
    }

    /**
     * Constructor con parámetros
     */
    public Criptomoneda(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
        this.operaciones = new ArrayList<>();
    }

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public ArrayList<Operacion> getOperaciones() {
        return operaciones;
    }

    // ============================================================
    // CONTRATOS DE LOS MÉTODOS A IMPLEMENTAR
    // ============================================================

    /**
     * REQ-7: Registrar una nueva operación
     *
     * IMPORTANTE: El método NO recibe un objeto Operacion ya creado.
     * Recibe los 5 parámetros sueltos y debe instanciar el objeto internamente.
     * Esto es pedagógico para practicar la instanciación.
     *
     * Pasos:
     * 1. Crear un nuevo objeto Operacion con los parámetros
     * 2. Agregarlo al ArrayList operaciones
     *
     * Ejemplo:
     * agregarOperacion("Compra", 0.5, 45000, "Lunes", 9)
     * Debe crear: new Operacion("Compra", 0.5, 45000, "Lunes", 9)
     * Y agregarlo al historial
     *
     * @param tipo Tipo de operación: "Compra" o "Venta"
     * @param cantidad Cantidad de unidades
     * @param precioUnitario Precio por unidad
     * @param dia Día de la semana
     * @param hora Hora en formato 24h
     */
    public void agregarOperacion(String tipo, double cantidad, double precioUnitario, String dia, int hora) {
        Operacion op = new Operacion(tipo, cantidad, precioUnitario, dia, hora);
        operaciones.add(op);
    }
    /**
     * REQ-8: Calcular cuántas unidades se han comprado en total
     *
     * Suma la cantidad de SOLO las operaciones de tipo "Compra".
     *
     * Patrón: Acumulador con filtro
     * Estructura: for + if para filtrar
     *
     * @return Total de unidades compradas
     */
    public double getCantidadComprada() {
        double total = 0;
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase("Compra")) {
                total += op.getCantidad();
            }
        }
        return total;
    }

    /**
     * REQ-9: Calcular cuántas unidades se han vendido en total
     *
     * Suma la cantidad de SOLO las operaciones de tipo "Venta".
     *
     * @return Total de unidades vendidas
     */
    public double getCantidadVendida() {
        double total = 0;
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase("Venta")) {
                total += op.getCantidad();
            }
        }
        return total;
    }

    /**
     * REQ-10: Calcular cuántas unidades tenemos disponibles actualmente
     *
     * Balance actual = Total comprado - Total vendido
     *
     * @return Cantidad actual que poseemos
     */
    public double getCantidadActual() {
        return getCantidadComprada() - getCantidadVendida();
    }
    /**
     * REQ-11: Calcular cuánto dinero hemos invertido comprando
     *
     * Suma el monto (SIN comisión) de todas las compras.
     *
     * @return Total invertido en dólares
     */
    public double getDineroInvertido() {
        double total = 0;
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase("Compra")) {
                total += op.getMontoOperacion();
            }
        }
        return total;
    }
    /**
     * REQ-12: Calcular cuánto dinero hemos recuperado vendiendo
     *
     * Suma el monto (SIN comisión) de todas las ventas.
     *
     * @return Total recuperado en dólares
     */
    public double getDineroRecuperado() {
        double total = 0;
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase("Venta")) {
                total += op.getMontoOperacion();
            }
        }
        return total;
    }
    /**
     * REQ-13: Calcular cuánto hemos pagado en comisiones
     *
     * Suma las comisiones de TODAS las operaciones (compras Y ventas).
     *
     * @return Total de comisiones pagadas
     */
    public double getComisionesTotales() {
        double total = 0;
        for (Operacion op : operaciones) {
            total += op.getComisionDolares();
        }
        return total;
    }

    /**
     * REQ-14: Calcular el precio promedio al que compramos
     *
     * Precio promedio = Dinero invertido / Cantidad comprada
     *
     * IMPORTANTE: Validar división por cero
     *
     * @return Precio promedio de compra
     */
    public double getPrecioPromedioCompra() {
        double cantidad = getCantidadComprada();
        if (cantidad == 0) return 0;
        return getDineroInvertido() / cantidad;
    }

    /**
     * REQ-15: Calcular el precio promedio al que vendimos
     *
     * Precio promedio = Dinero recuperado / Cantidad vendida
     *
     * @return Precio promedio de venta
     */
    public double getPrecioPromedioVenta() {
        double cantidad = getCantidadVendida();
        if (cantidad == 0) return 0;
        return getDineroRecuperado() / cantidad;
    }
    /**
     * REQ-16: Calcular la ganancia o pérdida realizada
     *
     * Ganancia = Dinero recuperado - Costo de lo vendido
     * Costo de lo vendido = Cantidad vendida × Precio promedio compra
     *
     * Solo tiene sentido si hay ventas.
     *
     * @return Ganancia realizada en dólares
     */
    public double getGananciaRealizada() {
        double vendida = getCantidadVendida();
        if (vendida == 0) return 0;

        double costoDeLoVendido = vendida * getPrecioPromedioCompra();
        return getDineroRecuperado() - costoDeLoVendido;
    }
    /**
     * REQ-17: Calcular la rentabilidad porcentual
     *
     * Rentabilidad % = ((Precio venta - Precio compra) / Precio compra) × 100
     *
     * @return Rentabilidad en porcentaje
     */
    public double getRentabilidadPorcentaje() {
        double avgCompra = getPrecioPromedioCompra();
        double avgVenta = getPrecioPromedioVenta();

        if (avgCompra == 0) return 0;

        return ((avgVenta - avgCompra) / avgCompra) * 100;
    }
    /**
     * REQ-18: Verificar si hay operaciones de venta
     *
     * Búsqueda booleana: retorna true apenas encuentra una venta.
     *
     * @return true si hay al menos una venta, false si no
     */
    public boolean tieneVentas() {
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase("Venta")) {
                return true;
            }
        }
        return false;
    }
    /**
     * REQ-19: Clasificar el estado de la inversión
     *
     * - "Sin ventas" si no hay ventas
     * - "Ganancia" si ganancia > 0
     * - "Pérdida" si ganancia ≤ 0
     *
     * @return Estado de la inversión
     */
    public String getEstado() {
        if (!tieneVentas()) {
            return "Sin ventas";
        }
        double ganancia = getGananciaRealizada();
        if (ganancia > 0) return "Ganancia";
        return "Pérdida";
    }

    /**
     * REQ-20: Obtener todas las operaciones de un tipo específico
     *
     * Filtra y retorna solo las operaciones que coinciden con el tipo.
     *
     * Patrón: Filtrado
     *
     * @param tipo "Compra" o "Venta"
     * @return ArrayList con las operaciones filtradas
     */
    public ArrayList<Operacion> obtenerOperacionesPorTipo(String tipo) {
        ArrayList<Operacion> filtradas = new ArrayList<>();
        for (Operacion op : operaciones) {
            if (op.getTipo().equalsIgnoreCase(tipo)) {
                filtradas.add(op);
            }
        }
        return filtradas;
    }

    /**
     * REQ-21: Obtener todas las operaciones de un día específico
     *
     * @param dia Día de la semana
     * @return ArrayList con las operaciones de ese día
     */
    public ArrayList<Operacion> obtenerOperacionesPorDia(String dia) {
        ArrayList<Operacion> filtradas = new ArrayList<>();
        for (Operacion op : operaciones) {
            if (op.getDia().equalsIgnoreCase(dia)) {
                filtradas.add(op);
            }
        }
        return filtradas;
    }
    /**
     * REQ-22: Obtener operaciones de un período específico
     *
     * @param periodo "Mañana", "Tarde" o "Noche"
     * @return ArrayList con las operaciones de ese período
     */
    public ArrayList<Operacion> obtenerOperacionesPorPeriodo(String periodo) {
        ArrayList<Operacion> filtradas = new ArrayList<>();
        for (Operacion op : operaciones) {
            if (op.getPeriodo().equalsIgnoreCase(periodo)) {
                filtradas.add(op);
            }
        }
        return filtradas;
    }
    /**
     * REQ-23: Encontrar la operación con la comisión más alta
     *
     * Patrón: Búsqueda de máximo
     *
     * @return La operación con mayor comisión, o null si no hay operaciones
     */
    public Operacion obtenerComisionMasAlta() {
        if (operaciones.isEmpty()) return null;

        Operacion mayor = operaciones.get(0);
        for (Operacion op : operaciones) {
            if (op.getComisionDolares() > mayor.getComisionDolares()) {
                mayor = op;
            }
        }
        return mayor;
    }

    /**
     * REQ-24: Encontrar la operación con la comisión más baja
     *
     * @return La operación con menor comisión, o null si no hay operaciones
     */
    public Operacion obtenerComisionMasBaja() {
        if (operaciones.isEmpty()) return null;

        Operacion menor = operaciones.get(0);
        for (Operacion op : operaciones) {
            if (op.getComisionDolares() < menor.getComisionDolares()) {
                menor = op;
            }
        }
        return menor;
    }
    /**
     * REQ-25: Calcular ganancia no realizada dado un precio de mercado actual
     *
     * La ganancia no realizada es la ganancia "en papel" de las unidades
     * que AÚN poseemos (no hemos vendido).
     *
     * ¿Por qué necesita el precio actual como parámetro?
     * El sistema NO conoce el precio actual del mercado (cambia cada segundo).
     * El usuario debe consultarlo en un exchange y pasárnoslo.
     *
     * Cálculo:
     * 1. Obtener cantidad actual que poseemos
     * 2. Calcular lo que pagamos: cantidad actual × precio promedio compra
     * 3. Calcular lo que vale ahora: cantidad actual × precio actual
     * 4. Ganancia no realizada = valor actual - costo pagado
     *
     * Ejemplo:
     * - Tenemos 0.7 BTC
     * - Pagamos promedio: $44,777.78
     * - Costo: 0.7 × 44,777.78 = $31,344.45
     * - Precio actual: $48,000
     * - Valor actual: 0.7 × 48,000 = $33,600
     * - Ganancia no realizada: $33,600 - $31,344.45 = $2,255.55
     *
     * @param precioActual Precio actual del mercado por unidad
     * @return Ganancia o pérdida no realizada en dólares
     */
    public double getGananciaNoRealizada(double precioActual) {
        double cantidadActual = getCantidadActual();
        if (cantidadActual == 0) return 0;

        double costoPagado = cantidadActual * getPrecioPromedioCompra();
        double valorActual = cantidadActual * precioActual;

        return valorActual - costoPagado;
    }

    /**
     * REQ-26: Calcular el precio de punto de equilibrio (break-even)
     *
     * El precio al cual debemos vender para NO perder dinero.
     * Considera la comisión mínima futura (0.5%).
     *
     * Cálculo:
     * 1. Obtener cantidad actual
     * 2. Calcular costo pagado: cantidad × precio promedio compra
     * 3. Factor de ajuste: 1 - 0.005 (porque perderemos 0.5% en comisión)
     * 4. Precio break-even = costo / (cantidad × factor)
     *
     * Interpretación:
     * - Si vendemos por ENCIMA de este precio: GANANCIA
     * - Si vendemos en este precio: EQUILIBRIO
     * - Si vendemos por DEBAJO: PÉRDIDA
     *
     * @return Precio de equilibrio en dólares
     */
    public double getPrecioBreakEven() {
        double cantidadActual = getCantidadActual();
        if (cantidadActual == 0) return 0;

        double costoPagado = cantidadActual * getPrecioPromedioCompra();

        double factor = 1 - 0.005; // 0.5% comisión futura mínima

        return costoPagado / (cantidadActual * factor);
    }
}