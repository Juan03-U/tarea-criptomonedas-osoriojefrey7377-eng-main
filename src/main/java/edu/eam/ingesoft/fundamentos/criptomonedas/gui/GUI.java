package edu.eam.ingesoft.fundamentos.criptomonedas.gui;

import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Criptomoneda;
import edu.eam.ingesoft.fundamentos.criptomonedas.logica.Wallet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Interfaz Gráfica de Usuario (GUI) para el Sistema de Wallet de Criptomonedas.
 * Utiliza Java Swing para proporcionar una interfaz visual interactiva.
 */
public class GUI extends JFrame {

    private Wallet wallet;

    // Componentes principales
    private JTabbedPane tabbedPane;
    private JLabel lblDueno;

    // Panel de Gestión
    private JTextField txtNombre, txtSimbolo;
    private JTable tablaCriptos;
    private DefaultTableModel modeloTabla;

    // Panel de Operaciones
    private JComboBox<String> cbSimboloOp, cbTipoOp, cbDia;
    private JTextField txtCantidad, txtPrecio;
    private JSpinner spinnerHora;
    private JTextArea txtLogOp;

    // Panel de Análisis
    private JComboBox<String> cbSimboloAnalisis;
    private JTextArea txtAnalisis;
    private JTextField txtPrecioActual;

    // Panel de Reportes
    private JTextArea txtReporte;

    public GUI() {
        wallet = new Wallet();
        inicializarComponentes();
        configurarVentana();
        mostrarDialogoInicial();
    }

    private void inicializarComponentes() {
        // Panel principal con pestañas
        tabbedPane = new JTabbedPane();

        // Crear los diferentes paneles
        tabbedPane.addTab("🏠 Inicio", crearPanelInicio());
        tabbedPane.addTab("💰 Gestión", crearPanelGestion());
        tabbedPane.addTab("📊 Operaciones", crearPanelOperaciones());
        tabbedPane.addTab("📈 Análisis", crearPanelAnalisis());
        tabbedPane.addTab("📋 Reportes", crearPanelReportes());

        add(tabbedPane);
    }

    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("Sistema de Wallet de Criptomonedas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Panel de información
        JPanel infoPanel = new JPanel(new GridLayout(8, 1, 10, 10));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información del Portafolio"));

        lblDueno = new JLabel("Dueño: No configurado");
        lblDueno.setFont(new Font("Arial", Font.BOLD, 16));

        infoPanel.add(lblDueno);
        infoPanel.add(new JLabel("Versión: 1.0"));
        infoPanel.add(new JLabel("Fundamentos de Programación"));
        infoPanel.add(new JLabel("Universidad EAM"));
        infoPanel.add(new JSeparator());

        JButton btnActualizarDueno = new JButton("Cambiar Dueño del Portafolio");
        btnActualizarDueno.addActionListener(e -> mostrarDialogoInicial());
        infoPanel.add(btnActualizarDueno);

        JButton btnResumen = new JButton("Ver Resumen Rápido");
        btnResumen.addActionListener(e -> mostrarResumenRapido());
        infoPanel.add(btnResumen);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(infoPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelGestion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior: formulario para agregar
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Agregar Nueva Criptomoneda"));

        formPanel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        formPanel.add(txtNombre);

        formPanel.add(new JLabel("Símbolo:"));
        txtSimbolo = new JTextField();
        formPanel.add(txtSimbolo);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarCriptomoneda());
        formPanel.add(new JLabel(""));
        formPanel.add(btnAgregar);

        // Panel central: tabla de criptomonedas
        String[] columnas = {"Nombre", "Símbolo", "Cantidad", "Operaciones", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCriptos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaCriptos);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Criptomonedas en el Portafolio"));

        // Panel inferior: botones de acción
        JPanel botonesPanel = new JPanel(new FlowLayout());

        JButton btnActualizar = new JButton("Actualizar Lista");
        btnActualizar.addActionListener(e -> actualizarTablaCriptos());
        botonesPanel.add(btnActualizar);

        JButton btnEliminar = new JButton("Ver Detalles");
        btnEliminar.addActionListener(e -> verDetallesCripto());
        botonesPanel.add(btnEliminar);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(botonesPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelOperaciones() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de formulario
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Registrar Operación"));

        formPanel.add(new JLabel("Tipo de Operación:"));
        cbTipoOp = new JComboBox<>(new String[]{"Compra", "Venta"});
        formPanel.add(cbTipoOp);

        formPanel.add(new JLabel("Criptomoneda:"));
        cbSimboloOp = new JComboBox<>();
        formPanel.add(cbSimboloOp);

        formPanel.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        formPanel.add(txtCantidad);

        formPanel.add(new JLabel("Precio Unitario:"));
        txtPrecio = new JTextField();
        formPanel.add(txtPrecio);

        formPanel.add(new JLabel("Día:"));
        cbDia = new JComboBox<>(new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"});
        formPanel.add(cbDia);

        formPanel.add(new JLabel("Hora (0-23):"));
        spinnerHora = new JSpinner(new SpinnerNumberModel(9, 0, 23, 1));
        formPanel.add(spinnerHora);

        // Panel de botones
        JPanel botonesPanel = new JPanel(new FlowLayout());
        JButton btnRegistrar = new JButton("Registrar Operación");
        btnRegistrar.addActionListener(e -> registrarOperacion());
        botonesPanel.add(btnRegistrar);

        JButton btnActualizarCombos = new JButton("Actualizar Lista de Criptos");
        btnActualizarCombos.addActionListener(e -> actualizarCombosCriptos());
        botonesPanel.add(btnActualizarCombos);

        // Panel de log
        txtLogOp = new JTextArea();
        txtLogOp.setEditable(false);
        txtLogOp.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollLog = new JScrollPane(txtLogOp);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Registro de Operaciones"));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(botonesPanel, BorderLayout.SOUTH);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollLog, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelAnalisis() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior: selector
        JPanel selectorPanel = new JPanel(new FlowLayout());
        selectorPanel.add(new JLabel("Criptomoneda:"));
        cbSimboloAnalisis = new JComboBox<>();
        selectorPanel.add(cbSimboloAnalisis);

        selectorPanel.add(new JLabel("Precio Actual:"));
        txtPrecioActual = new JTextField(10);
        selectorPanel.add(txtPrecioActual);

        JButton btnAnalizar = new JButton("Analizar");
        btnAnalizar.addActionListener(e -> analizarCriptomoneda());
        selectorPanel.add(btnAnalizar);

        JButton btnActualizarAnalisis = new JButton("Actualizar Lista");
        btnActualizarAnalisis.addActionListener(e -> actualizarCombosCriptos());
        selectorPanel.add(btnActualizarAnalisis);

        JButton btnPortafolio = new JButton("Análisis del Portafolio");
        btnPortafolio.addActionListener(e -> analizarPortafolio());
        selectorPanel.add(btnPortafolio);

        // Panel central: área de texto para resultados
        txtAnalisis = new JTextArea();
        txtAnalisis.setEditable(false);
        txtAnalisis.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollAnalisis = new JScrollPane(txtAnalisis);
        scrollAnalisis.setBorder(BorderFactory.createTitledBorder("Resultado del Análisis"));

        panel.add(selectorPanel, BorderLayout.NORTH);
        panel.add(scrollAnalisis, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de botones
        JPanel botonesPanel = new JPanel(new FlowLayout());

        JButton btnCompleto = new JButton("Reporte Completo");
        btnCompleto.addActionListener(e -> generarReporteCompleto());
        botonesPanel.add(btnCompleto);

        JButton btnGanancias = new JButton("Con Ganancias");
        btnGanancias.addActionListener(e -> mostrarCriptosGanancias());
        botonesPanel.add(btnGanancias);

        JButton btnPerdidas = new JButton("Con Pérdidas");
        btnPerdidas.addActionListener(e -> mostrarCriptosPerdidas());
        botonesPanel.add(btnPerdidas);

        JButton btnHodl = new JButton("Sin Ventas (HODL)");
        btnHodl.addActionListener(e -> mostrarCriptosHodl());
        botonesPanel.add(btnHodl);

        // Área de texto para reportes
        txtReporte = new JTextArea();
        txtReporte.setEditable(false);
        txtReporte.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollReporte = new JScrollPane(txtReporte);
        scrollReporte.setBorder(BorderFactory.createTitledBorder("Reporte"));

        panel.add(botonesPanel, BorderLayout.NORTH);
        panel.add(scrollReporte, BorderLayout.CENTER);

        return panel;
    }

    private void configurarVentana() {
        setTitle("Sistema de Wallet de Criptomonedas - EAM");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Icono de la ventana (opcional)
        try {
            // Puedes agregar un icono aquí si lo deseas
        } catch (Exception e) {
            // Ignorar si no hay icono
        }
    }

    private void mostrarDialogoInicial() {
        String nombre = JOptionPane.showInputDialog(this,
            "Ingrese el nombre del dueño del portafolio:",
            "Configuración Inicial",
            JOptionPane.QUESTION_MESSAGE);

        if (nombre != null && !nombre.trim().isEmpty()) {
            wallet.setNombreDueno(nombre);
            lblDueno.setText("Dueño: " + nombre);
            JOptionPane.showMessageDialog(this,
                "Portafolio configurado para: " + nombre,
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void agregarCriptomoneda() {
        String nombre = txtNombre.getText().trim();
        String simbolo = txtSimbolo.getText().trim().toUpperCase();

        if (nombre.isEmpty() || simbolo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor complete todos los campos",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (wallet.existeCriptomoneda(simbolo)) {
            JOptionPane.showMessageDialog(this,
                "Ya existe una criptomoneda con el símbolo: " + simbolo,
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        wallet.agregarCriptomoneda(nombre, simbolo);
        JOptionPane.showMessageDialog(this,
            "Criptomoneda agregada: " + nombre + " (" + simbolo + ")",
            "Éxito",
            JOptionPane.INFORMATION_MESSAGE);

        txtNombre.setText("");
        txtSimbolo.setText("");
        actualizarTablaCriptos();
        actualizarCombosCriptos();
    }

    private void actualizarTablaCriptos() {
        modeloTabla.setRowCount(0);
        for (Criptomoneda cripto : wallet.getCriptomonedas()) {
            Object[] fila = {
                cripto.getNombre(),
                cripto.getSimbolo(),
                String.format("%.4f", cripto.getCantidadActual()),
                cripto.getOperaciones().size(),
                cripto.getEstado()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void verDetallesCripto() {
        int fila = tablaCriptos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione una criptomoneda",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String simbolo = (String) modeloTabla.getValueAt(fila, 1);
        Criptomoneda cripto = wallet.buscarCriptomoneda(simbolo);

        if (cripto != null) {
            StringBuilder info = new StringBuilder();
            info.append("CRIPTOMONEDA: ").append(cripto.getNombre()).append(" (").append(cripto.getSimbolo()).append(")\n\n");
            info.append("Cantidad comprada: ").append(String.format("%.4f", cripto.getCantidadComprada())).append("\n");
            info.append("Cantidad vendida: ").append(String.format("%.4f", cripto.getCantidadVendida())).append("\n");
            info.append("Cantidad actual: ").append(String.format("%.4f", cripto.getCantidadActual())).append("\n\n");
            info.append("Dinero invertido: $").append(String.format("%,.2f", cripto.getDineroInvertido())).append("\n");
            info.append("Dinero recuperado: $").append(String.format("%,.2f", cripto.getDineroRecuperado())).append("\n");
            info.append("Comisiones: $").append(String.format("%,.2f", cripto.getComisionesTotales())).append("\n\n");

            if (cripto.tieneVentas()) {
                info.append("Ganancia: $").append(String.format("%,.2f", cripto.getGananciaRealizada())).append("\n");
                info.append("Rentabilidad: ").append(String.format("%.2f", cripto.getRentabilidadPorcentaje())).append("%\n");
            }

            info.append("\nEstado: ").append(cripto.getEstado());
            info.append("\nOperaciones: ").append(cripto.getOperaciones().size());

            JOptionPane.showMessageDialog(this, info.toString(), "Detalles de " + cripto.getNombre(), JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void actualizarCombosCriptos() {
        cbSimboloOp.removeAllItems();
        cbSimboloAnalisis.removeAllItems();

        for (Criptomoneda cripto : wallet.getCriptomonedas()) {
            String item = cripto.getSimbolo() + " - " + cripto.getNombre();
            cbSimboloOp.addItem(item);
            cbSimboloAnalisis.addItem(item);
        }
    }

    private void registrarOperacion() {
        try {
            String tipo = (String) cbTipoOp.getSelectedItem();
            String simboloItem = (String) cbSimboloOp.getSelectedItem();

            if (simboloItem == null) {
                JOptionPane.showMessageDialog(this,
                    "Primero agregue criptomonedas al portafolio",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            String simbolo = simboloItem.split(" - ")[0];
            double cantidad = Double.parseDouble(txtCantidad.getText());
            double precio = Double.parseDouble(txtPrecio.getText());
            String dia = (String) cbDia.getSelectedItem();
            int hora = (Integer) spinnerHora.getValue();

            if (tipo.equals("Compra")) {
                wallet.registrarCompra(simbolo, cantidad, precio, dia, hora);
            } else {
                wallet.registrarVenta(simbolo, cantidad, precio, dia, hora);
            }

            String log = String.format("[%s] %s: %.4f %s a $%,.2f (%s %d:00)\n",
                java.time.LocalTime.now().toString().substring(0, 8),
                tipo, cantidad, simbolo, precio, dia, hora);
            txtLogOp.append(log);
            txtLogOp.setCaretPosition(txtLogOp.getDocument().getLength());

            txtCantidad.setText("");
            txtPrecio.setText("");

            JOptionPane.showMessageDialog(this,
                "Operación registrada exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);

            actualizarTablaCriptos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Por favor ingrese valores numéricos válidos",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void analizarCriptomoneda() {
        String simboloItem = (String) cbSimboloAnalisis.getSelectedItem();

        if (simboloItem == null) {
            JOptionPane.showMessageDialog(this,
                "No hay criptomonedas para analizar",
                "Información",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String simbolo = simboloItem.split(" - ")[0];
        Criptomoneda cripto = wallet.buscarCriptomoneda(simbolo);

        if (cripto == null) {
            txtAnalisis.setText("Criptomoneda no encontrada.");
            return;
        }

        StringBuilder analisis = new StringBuilder();
        analisis.append("═══════════════════════════════════════════════════════\n");
        analisis.append("  ANÁLISIS: ").append(cripto.getNombre()).append(" (").append(cripto.getSimbolo()).append(")\n");
        analisis.append("═══════════════════════════════════════════════════════\n\n");

        analisis.append("CANTIDADES:\n");
        analisis.append("  Compradas: ").append(String.format("%.4f", cripto.getCantidadComprada())).append("\n");
        analisis.append("  Vendidas:  ").append(String.format("%.4f", cripto.getCantidadVendida())).append("\n");
        analisis.append("  Actual:    ").append(String.format("%.4f", cripto.getCantidadActual())).append("\n\n");

        analisis.append("FINANCIERO:\n");
        analisis.append("  Invertido:    $").append(String.format("%,15.2f", cripto.getDineroInvertido())).append("\n");
        analisis.append("  Recuperado:   $").append(String.format("%,15.2f", cripto.getDineroRecuperado())).append("\n");
        analisis.append("  Precio prom. compra: $").append(String.format("%,10.2f", cripto.getPrecioPromedioCompra())).append("\n");

        if (cripto.tieneVentas()) {
            analisis.append("  Precio prom. venta:  $").append(String.format("%,10.2f", cripto.getPrecioPromedioVenta())).append("\n");
            analisis.append("  Ganancia realizada:  $").append(String.format("%,10.2f", cripto.getGananciaRealizada())).append("\n");
            analisis.append("  Rentabilidad:         ").append(String.format("%10.2f", cripto.getRentabilidadPorcentaje())).append("%\n");
        }

        analisis.append("  Comisiones:   $").append(String.format("%,15.2f", cripto.getComisionesTotales())).append("\n\n");

        // Análisis con precio actual
        if (cripto.getCantidadActual() > 0 && !txtPrecioActual.getText().trim().isEmpty()) {
            try {
                double precioActual = Double.parseDouble(txtPrecioActual.getText());
                analisis.append("ANÁLISIS CON PRECIO ACTUAL: $").append(String.format("%,.2f", precioActual)).append("\n");
                analisis.append("  Ganancia no realizada: $").append(String.format("%,10.2f", cripto.getGananciaNoRealizada(precioActual))).append("\n");
                analisis.append("  Precio break-even:     $").append(String.format("%,10.2f", cripto.getPrecioBreakEven())).append("\n\n");
            } catch (NumberFormatException e) {
                // Ignorar si el precio no es válido
            }
        }

        analisis.append("OPERACIONES: ").append(cripto.getOperaciones().size()).append("\n");
        analisis.append("ESTADO: ").append(cripto.getEstado()).append("\n");

        txtAnalisis.setText(analisis.toString());
    }

    private void analizarPortafolio() {
        StringBuilder analisis = new StringBuilder();
        analisis.append("═══════════════════════════════════════════════════════\n");
        analisis.append("  ANÁLISIS DEL PORTAFOLIO COMPLETO\n");
        analisis.append("═══════════════════════════════════════════════════════\n\n");

        analisis.append("VALORES TOTALES:\n");
        analisis.append("  Invertido:    $").append(String.format("%,15.2f", wallet.calcularValorTotalInvertido())).append("\n");
        analisis.append("  Recuperado:   $").append(String.format("%,15.2f", wallet.calcularValorTotalRecuperado())).append("\n");
        analisis.append("  Ganancia:     $").append(String.format("%,15.2f", wallet.calcularGananciaTotalPortafolio())).append("\n");
        analisis.append("  Comisiones:   $").append(String.format("%,15.2f", wallet.calcularComisionesTotalesPortafolio())).append("\n\n");

        Criptomoneda mejor = wallet.obtenerCriptoConMejorRentabilidad();
        if (mejor != null) {
            analisis.append("MEJOR INVERSIÓN:\n");
            analisis.append("  ").append(mejor.getNombre()).append(" (").append(mejor.getSimbolo()).append(")\n");
            analisis.append("  Rentabilidad: ").append(String.format("%.2f", mejor.getRentabilidadPorcentaje())).append("%\n\n");
        }

        Criptomoneda peor = wallet.obtenerCriptoConPeorRentabilidad();
        if (peor != null) {
            analisis.append("PEOR INVERSIÓN:\n");
            analisis.append("  ").append(peor.getNombre()).append(" (").append(peor.getSimbolo()).append(")\n");
            analisis.append("  Rentabilidad: ").append(String.format("%.2f", peor.getRentabilidadPorcentaje())).append("%\n\n");
        }

        analisis.append("ESTADÍSTICAS:\n");
        analisis.append("  Total operaciones: ").append(wallet.contarTotalOperaciones()).append("\n");
        analisis.append("  Compras:           ").append(wallet.contarOperacionesPorTipo("Compra")).append("\n");
        analisis.append("  Ventas:            ").append(wallet.contarOperacionesPorTipo("Venta")).append("\n");
        analisis.append("  Día más operado:   ").append(wallet.obtenerDiaMasOperado()).append("\n");
        analisis.append("  Período más operado: ").append(wallet.obtenerPeriodoMasOperado()).append("\n");

        txtAnalisis.setText(analisis.toString());
    }

    private void generarReporteCompleto() {
        txtReporte.setText(wallet.generarReporteCompleto());
    }

    private void mostrarCriptosGanancias() {
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosConGanancias();
        StringBuilder reporte = new StringBuilder();
        reporte.append("CRIPTOMONEDAS CON GANANCIAS\n");
        reporte.append("═══════════════════════════════════════════════════════\n\n");

        if (criptos.isEmpty()) {
            reporte.append("No hay criptomonedas con ganancias.\n");
        } else {
            for (Criptomoneda cripto : criptos) {
                reporte.append(cripto.getNombre()).append(" (").append(cripto.getSimbolo()).append(")\n");
                reporte.append("  Ganancia: $").append(String.format("%,.2f", cripto.getGananciaRealizada()));
                reporte.append(" (").append(String.format("%.2f", cripto.getRentabilidadPorcentaje())).append("%)\n\n");
            }
        }

        txtReporte.setText(reporte.toString());
    }

    private void mostrarCriptosPerdidas() {
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosConPerdidas();
        StringBuilder reporte = new StringBuilder();
        reporte.append("CRIPTOMONEDAS CON PÉRDIDAS\n");
        reporte.append("═══════════════════════════════════════════════════════\n\n");

        if (criptos.isEmpty()) {
            reporte.append("No hay criptomonedas con pérdidas.\n");
        } else {
            for (Criptomoneda cripto : criptos) {
                reporte.append(cripto.getNombre()).append(" (").append(cripto.getSimbolo()).append(")\n");
                reporte.append("  Pérdida: $").append(String.format("%,.2f", cripto.getGananciaRealizada()));
                reporte.append(" (").append(String.format("%.2f", cripto.getRentabilidadPorcentaje())).append("%)\n\n");
            }
        }

        txtReporte.setText(reporte.toString());
    }

    private void mostrarCriptosHodl() {
        ArrayList<Criptomoneda> criptos = wallet.obtenerCriptosSinVentas();
        StringBuilder reporte = new StringBuilder();
        reporte.append("CRIPTOMONEDAS SIN VENTAS (HODL)\n");
        reporte.append("═══════════════════════════════════════════════════════\n\n");

        if (criptos.isEmpty()) {
            reporte.append("No hay criptomonedas sin ventas.\n");
        } else {
            for (Criptomoneda cripto : criptos) {
                reporte.append(cripto.getNombre()).append(" (").append(cripto.getSimbolo()).append(")\n");
                reporte.append("  Cantidad: ").append(String.format("%.4f", cripto.getCantidadActual())).append(" unidades\n");
                reporte.append("  Invertido: $").append(String.format("%,.2f", cripto.getDineroInvertido())).append("\n\n");
            }
        }

        txtReporte.setText(reporte.toString());
    }

    private void mostrarResumenRapido() {
        StringBuilder resumen = new StringBuilder();
        resumen.append("RESUMEN DEL PORTAFOLIO\n\n");
        resumen.append("Criptomonedas: ").append(wallet.getCriptomonedas().size()).append("\n");
        resumen.append("Total operaciones: ").append(wallet.contarTotalOperaciones()).append("\n");
        resumen.append("Invertido: $").append(String.format("%,.2f", wallet.calcularValorTotalInvertido())).append("\n");
        resumen.append("Recuperado: $").append(String.format("%,.2f", wallet.calcularValorTotalRecuperado())).append("\n");
        resumen.append("Ganancia: $").append(String.format("%,.2f", wallet.calcularGananciaTotalPortafolio())).append("\n");

        JOptionPane.showMessageDialog(this, resumen.toString(), "Resumen Rápido", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Configurar el look and feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear y mostrar la GUI en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            GUI gui = new GUI();
            gui.setVisible(true);
        });
    }
}
