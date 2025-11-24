package edu.eam.ingesoft.fundamentos.criptomonedas.logica;

/**
 * Clase que representa una operación de compra o venta de criptomonedas.
 *
 * Una operación registra todos los datos necesarios para calcular comisiones
 * y costos asociados a una transacción.
 */
public class Operacion {

    private String tipo;            // "Compra" o "Venta"
    private double cantidad;        // Cantidad de unidades
    private double precioUnitario;  // Precio por unidad en dólares
    private String dia;             // Día de la semana
    private int hora;               // Hora en formato 24h (0-23)

    /**
     * Constructor vacío
     */
    public Operacion() {
    }

    /**
     * Constructor con parámetros
     */
    public Operacion(String tipo, double cantidad, double precioUnitario, String dia, int hora) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.dia = dia;
        this.hora = hora;
    }

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    // ============================================================
    // CONTRATOS DE LOS MÉTODOS A IMPLEMENTAR
    // ============================================================

    /**
     * REQ-1: Determinar el período del día automáticamente
     *
     * Clasifica la hora de la operación en uno de tres períodos del día.
     * Esto es necesario para calcular el ajuste de comisión por período.
     *
     * Reglas:
     * - Mañana: 6:00 a 11:59
     * - Tarde: 12:00 a 17:59
     * - Noche: 18:00 a 5:59
     *
     * Ejemplo:
     * - hora = 9 → retorna "Mañana"
     * - hora = 14 → retorna "Tarde"
     * - hora = 22 → retorna "Noche"
     *
     * Estructura requerida: Decisión lógica con rangos
     *
     * @return El período del día: "Mañana", "Tarde" o "Noche"
     */
    public String getPeriodo() {
        if (hora >= 6 && hora <= 11) {
            return "Mañana";
        } else if (hora >= 12 && hora <= 17) {
            return "Tarde";
        } else {
            return "Noche";
        }
    }
    /**
     * REQ-2: Calcular el monto total de la operación
     *
     * Calcula el valor bruto de la transacción antes de comisiones.
     *
     * Fórmula: cantidad × precioUnitario
     *
     * Ejemplo:
     * - cantidad = 0.5 BTC
     * - precioUnitario = $45,000
     * - monto = 0.5 × 45,000 = $22,500
     *
     * @return El monto total de la operación en dólares
     */
    public double getMontoOperacion() {
        return cantidad * precioUnitario;
    }

    /**
     * REQ-3: Calcular el porcentaje de comisión aplicable
     *
     * Determina el porcentaje total de comisión sumando la comisión base
     * (según el día) y el ajuste por período (según la hora).
     *
     * Comisión Base por Día:
     * - Lunes a Viernes: 0.5%
     * - Sábado: 0.8%
     * - Domingo: 1.0%
     *
     * Ajuste por Período:
     * - Mañana: +0.0%
     * - Tarde: +0.2%
     * - Noche: +0.5%
     *
     * Comisión Total = Base + Ajuste
     *
     * Ejemplo:
     * - Sábado a las 22:00
     * - Base: 0.8% + Ajuste noche: 0.5% = 1.3%
     *
     * Estructura requerida: Decisión lógica con dos criterios
     *
     * @return El porcentaje de comisión total
     */
    public double getComisionPorcentaje() {

        double baseDia;

        switch (dia.toLowerCase()) {
            case "lunes":
            case "martes":
            case "miércoles":
            case "miercoles":
            case "jueves":
            case "viernes":
                baseDia = 0.5;
                break;

            case "sábado":
            case "sabado":
                baseDia = 0.8;
                break;

            case "domingo":
                baseDia = 1.0;
                break;

            default:
                baseDia = 0.5; // Default seguro
        }

        double ajuste;

        String periodo = getPeriodo();

        switch (periodo) {
            case "Mañana":
                ajuste = 0.0;
                break;
            case "Tarde":
                ajuste = 0.2;
                break;
            default:
                // Noche
                ajuste = 0.5;
                break;
        }

        return baseDia + ajuste;
    }
    /**
     * REQ-4: Calcular la comisión en dólares
     *
     * Convierte el porcentaje de comisión a un valor monetario.
     *
     * Fórmula: monto × (comisión% / 100)
     *
     * Ejemplo:
     * - monto = $22,500
     * - comisión = 1.3%
     * - comisión en $ = 22,500 × 0.013 = $292.50
     *
     * @return La comisión en dólares
     */
    public double getComisionDolares() {
        return getMontoOperacion() * (getComisionPorcentaje() / 100.0);
    }

    /**
     * REQ-5: Calcular cuánto dinero sale de la cuenta en una compra
     *
     * En una compra, el trader paga el monto MÁS la comisión.
     * En una venta, este método retorna 0 (porque no sale dinero, entra).
     *
     * Fórmula (si es Compra): monto + comisión
     * Fórmula (si es Venta): 0
     *
     * Ejemplo (Compra):
     * - monto = $22,500
     * - comisión = $292.50
     * - costo total = $22,792.50
     *
     * Estructura requerida: Decisión condicional según tipo
     *
     * @return El costo total en dólares (solo para compras)
     */
    public double getCostoTotal() {
        if (tipo.equalsIgnoreCase("Compra")) {
            return getMontoOperacion() + getComisionDolares();
        }
        return 0;
    }


    /**
     * REQ-6: Calcular cuánto dinero entra a la cuenta en una venta
     *
     * En una venta, el trader recibe el monto MENOS la comisión.
     * En una compra, este método retorna 0 (porque no entra dinero, sale).
     *
     * Fórmula (si es Venta): monto - comisión
     * Fórmula (si es Compra): 0
     *
     * Ejemplo (Venta):
     * - monto = $15,600
     * - comisión = $203
     * - ingreso neto = $15,397
     *
     * Estructura requerida: Decisión condicional según tipo
     *
     * @return El ingreso neto en dólares (solo para ventas)
     */
    public double getIngresoNeto() {
        if (tipo.equalsIgnoreCase("Venta")) {
            return getMontoOperacion() - getComisionDolares();
        }
        return 0;}



    }