package edu.eam.ingesoft.fundamentos.criptomonedas.logica;

import java.util.ArrayList;

/**
 * Clase que representa un portafolio (wallet) de criptomonedas.
 *
 * Gestiona múltiples criptomonedas y permite análisis consolidado
 * del rendimiento del portafolio completo.
 */
public class Wallet {

    private String nombreDueno;                         // Dueño del portafolio
    private ArrayList<Criptomoneda> criptomonedas;     // Colección de criptomonedas

    public Wallet() {
        this.criptomonedas = new ArrayList<>();
    }

    public Wallet(String nombreDueno) {
        this.nombreDueno = nombreDueno;
        this.criptomonedas = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombreDueno() {
        return nombreDueno;
    }

    public void setNombreDueno(String nombreDueno) {
        this.nombreDueno = nombreDueno;
    }

    public ArrayList<Criptomoneda> getCriptomonedas() {
        return criptomonedas;
    }

    // ============================================================
    // CONTRATOS DE LOS MÉTODOS A IMPLEMENTAR
    // ============================================================

    // REQ-27: Agregar criptomoneda - Recibe parámetros sueltos e instancia internamente
    public void agregarCriptomoneda(String nombre, String simbolo) {
        Criptomoneda cr = new Criptomoneda(nombre, simbolo);
        criptomonedas.add(cr);
    }


    // REQ-28: Buscar criptomoneda por símbolo - Retorna objeto o null
    public Criptomoneda buscarCriptomoneda(String simbolo) {
        for (Criptomoneda cr : criptomonedas) {
            if (cr.getSimbolo().equalsIgnoreCase(simbolo)) {
                return cr;
            }
        }
        return null;
    }

    // REQ-29: Verificar si existe criptomoneda - Retorna boolean
    public boolean existeCriptomoneda(String simbolo) {
        return buscarCriptomoneda(simbolo) != null;
    }

    // REQ-30: Registrar compra - Delega a la criptomoneda correspondiente
    public void registrarCompra(String simbolo, double cantidad, double precio, String dia, int hora) {
        Criptomoneda cr = buscarCriptomoneda(simbolo);
        if (cr != null) {
            cr.agregarOperacion("Compra", cantidad, precio, dia, hora);
        }
    }
    // REQ-31: Registrar venta - Delega a la criptomoneda correspondiente
    public void registrarVenta(String simbolo, double cantidad, double precio, String dia, int hora) {
        Criptomoneda cr = buscarCriptomoneda(simbolo);
        if (cr != null) {
            cr.agregarOperacion("Venta", cantidad, precio, dia, hora);
        }
    }

    // REQ-32: Calcular valor total invertido - Suma de todas las criptos
    public double calcularValorTotalInvertido() {
        double total = 0;
        for (Criptomoneda cr : criptomonedas) {
            total += cr.getDineroInvertido();
        }
        return total;
    }


    // REQ-33: Calcular valor total recuperado - Suma de todas las ventas
    public double calcularValorTotalRecuperado() {
        double total = 0;
        for (Criptomoneda cr : criptomonedas) {
            total += cr.getDineroRecuperado();
        }
        return total;
    }

    // REQ-34: Calcular ganancia total del portafolio
    public double calcularGananciaTotalPortafolio() {
        double total = 0;
        for (Criptomoneda cr : criptomonedas) {
            total += cr.getGananciaRealizada();
        }
        return total;
    }

    // REQ-35: Calcular comisiones totales del portafolio
    public double calcularComisionesTotalesPortafolio() {
        double total = 0;
        for (Criptomoneda cr : criptomonedas) {
            total += cr.getComisionesTotales();
        }
        return total;
    }

    // REQ-36: Calcular porcentaje de comisiones sobre ganancias
    public double calcularPorcentajeComisionesSobreGanancias() {
        double ganancia = calcularGananciaTotalPortafolio();
        if (ganancia == 0) return 0;

        return (calcularComisionesTotalesPortafolio() / ganancia) * 100;
    }

    // REQ-37: Encontrar criptomoneda con mejor rentabilidad
    public Criptomoneda obtenerCriptoConMejorRentabilidad() {
        if (criptomonedas.isEmpty()) return null;

        Criptomoneda mejor = criptomonedas.get(0);
        for (Criptomoneda c : criptomonedas) {
            if (c.getRentabilidadPorcentaje() > mejor.getRentabilidadPorcentaje()) {
                mejor = c;
            }
        }
        return mejor;
    }

    // REQ-38: Encontrar criptomoneda con peor rentabilidad
    public Criptomoneda obtenerCriptoConPeorRentabilidad() {
        if (criptomonedas.isEmpty()) return null;

        Criptomoneda peor = criptomonedas.get(0);
        for (Criptomoneda c : criptomonedas) {
            if (c.getRentabilidadPorcentaje() < peor.getRentabilidadPorcentaje()) {
                peor = c;
            }
        }
        return peor;
    }
    // REQ-39: Obtener lista de criptomonedas en ganancia
    public ArrayList<Criptomoneda> obtenerCriptosConGanancias() {
        ArrayList<Criptomoneda> lista = new ArrayList<>();
        for (Criptomoneda c : criptomonedas) {
            if (c.getEstado().equalsIgnoreCase("Ganancia")) {
                lista.add(c);
            }
        }
        return lista;
    }

    // REQ-40: Obtener lista de criptomonedas en pérdida
    public ArrayList<Criptomoneda> obtenerCriptosConPerdidas() {
        ArrayList<Criptomoneda> lista = new ArrayList<>();
        for (Criptomoneda c : criptomonedas) {
            if (c.getEstado().equalsIgnoreCase("Pérdida")) {
                lista.add(c);
            }
        }
        return lista;
    }


    // REQ-41: Obtener criptomonedas sin ventas
    public ArrayList<Criptomoneda> obtenerCriptosSinVentas() {
        ArrayList<Criptomoneda> lista = new ArrayList<>();
        for (Criptomoneda c : criptomonedas) {
            if (!c.tieneVentas()) lista.add(c);
        }
        return lista;
    }

    // REQ-42: Encontrar la criptomoneda más operada
    public Criptomoneda obtenerCriptoConMasOperaciones() {
        if (criptomonedas.isEmpty()) return null;

        Criptomoneda mayor = criptomonedas.get(0);
        for (Criptomoneda c : criptomonedas) {
            if (c.getOperaciones().size() > mayor.getOperaciones().size()) {
                mayor = c;
            }
        }
        return mayor;
    }

    // REQ-43: Contar operaciones totales del portafolio
    public int contarTotalOperaciones() {
        int total = 0;
        for (Criptomoneda c : criptomonedas) {
            total += c.getOperaciones().size();
        }
        return total;
    }

    // REQ-44: Contar operaciones por tipo en todo el portafolio
    public int contarOperacionesPorTipo(String tipo) {
        int total = 0;
        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {
                if (o.getTipo().equalsIgnoreCase(tipo)) {
                    total++;
                }
            }
        }
        return total;
    }

    // REQ-45: Obtener todas las operaciones de un día (consolidado)
    public ArrayList<Operacion> obtenerOperacionesPorDia(String dia) {
        ArrayList<Operacion> lista = new ArrayList<>();
        for (Criptomoneda c : criptomonedas) {
            lista.addAll(c.obtenerOperacionesPorDia(dia));
        }
        return lista;
    }

    // REQ-46: Obtener operaciones de un período (consolidado)
    public ArrayList<Operacion> obtenerOperacionesPorPeriodo(String periodo) {
        ArrayList<Operacion> lista = new ArrayList<>();
        for (Criptomoneda c : criptomonedas) {
            lista.addAll(c.obtenerOperacionesPorPeriodo(periodo));
        }
        return lista;
    }
    // REQ-47: Encontrar la operación más grande del portafolio
    public Operacion obtenerOperacionMasGrande() {
        Operacion mayor = null;

        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {
                if (mayor == null || o.getMontoOperacion() > mayor.getMontoOperacion()) {
                    mayor = o;
                }
            }
        }
        return mayor;
    }

    // REQ-48: Obtener operaciones con comisión alta (> 1%)
    public ArrayList<Operacion> obtenerOperacionesConComisionAlta() {
        ArrayList<Operacion> lista = new ArrayList<>();

        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {
                if (o.getComisionDolares() > o.getMontoOperacion() * 0.01) {
                    lista.add(o);
                }
            }
        }
        return lista;
    }

    // REQ-49: Determinar el día más operado
    public String obtenerDiaMasOperado() {
        ArrayList<String> dias = new ArrayList<>();
        ArrayList<Integer> conteos = new ArrayList<>();

        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {

                String dia = o.getDia();
                int index = dias.indexOf(dia);

                if (index == -1) {
                    dias.add(dia);
                    conteos.add(1);
                } else {
                    conteos.set(index, conteos.get(index) + 1);
                }
            }
        }

        String diaMayor = null;
        int max = 0;

        for (int i = 0; i < dias.size(); i++) {
            if (conteos.get(i) > max) {
                max = conteos.get(i);
                diaMayor = dias.get(i);
            }
        }

        return diaMayor;
    }

    // REQ-50: Determinar el período más operado
    public String obtenerPeriodoMasOperado() {

        ArrayList<String> periodos = new ArrayList<>();
        ArrayList<Integer> conteos = new ArrayList<>();

        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {

                String periodo = o.getPeriodo();
                int index = periodos.indexOf(periodo);

                if (index == -1) {
                    periodos.add(periodo);
                    conteos.add(1);
                } else {
                    conteos.set(index, conteos.get(index) + 1);
                }
            }
        }

        String periodoMayor = null;
        int max = 0;

        for (int i = 0; i < periodos.size(); i++) {
            if (conteos.get(i) > max) {
                max = conteos.get(i);
                periodoMayor = periodos.get(i);
            }
        }

        return periodoMayor;
    }

    // REQ-51: Obtener días únicos operados
    public ArrayList<String> obtenerDiasOperados() {
        ArrayList<String> dias = new ArrayList<>();

        for (Criptomoneda c : criptomonedas) {
            for (Operacion o : c.getOperaciones()) {
                if (!dias.contains(o.getDia())) {
                    dias.add(o.getDia());
                }
            }
        }
        return dias;
    }

    // REQ-52: Generar reporte completo
    public String generarReporteCompleto() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== REPORTE DEL PORTAFOLIO ===\n");
        sb.append("Dueño: ").append(nombreDueno).append("\n");
        sb.append("Criptomonedas: ").append(criptomonedas.size()).append("\n\n");

        for (Criptomoneda c : criptomonedas) {
            sb.append(">> ").append(c.getNombre()).append(" (").append(c.getSimbolo()).append(")\n");
            sb.append("Cantidad actual: ").append(c.getCantidadActual()).append("\n");
            sb.append("Ganancia realizada: ").append(c.getGananciaRealizada()).append("\n");
            sb.append("Estado: ").append(c.getEstado()).append("\n\n");
        }

        sb.append("Total invertido: ").append(calcularValorTotalInvertido()).append("\n");
        sb.append("Total recuperado: ").append(calcularValorTotalRecuperado()).append("\n");
        sb.append("Ganancia total: ").append(calcularGananciaTotalPortafolio()).append("\n");
        sb.append("Comisiones: ").append(calcularComisionesTotalesPortafolio()).append("\n");

        return sb.toString();
    }

}
