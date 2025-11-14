import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GestionInsumos extends JFrame {
    private JPanel panelPrincipal;
    private Connection conexion;

    // Datos del usuario logueado
    private String nombreUsuario;
    private String tipoUsuario;
    private int idUsuario;

    public GestionInsumos(String correo, String tipo, int id) {
        this.nombreUsuario = correo;
        this.tipoUsuario = tipo;
        this.idUsuario = id;

        inicializarComponentes();
        conectar();

        setTitle("Gestión de Insumos - Express Delivery");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panelPrincipal);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void inicializarComponentes() {
        panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // Panel superior con título y usuario
        JPanel panelSuperior = crearPanelSuperior();

        // Panel de pestañas
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(new Font("Arial", Font.BOLD, 13));

        // Pestaña 1: Registrar salida o consumo
        JPanel panelSalida = crearPanelSalida();
        pestanas.addTab("Registrar Salida/Consumo", panelSalida);

        // Pestaña 2: Registrar insumos
        JPanel panelInsumos = crearPanelInsumos();
        pestanas.addTab("Registrar Insumos", panelInsumos);

        // Pestaña 3: Consultar insumos
        JPanel panelConsulta = crearPanelConsulta();
        pestanas.addTab("Consultar Insumos", panelConsulta);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(pestanas, BorderLayout.CENTER);
    }

    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblTitulo = new JLabel("EXPRESS DELIVERY - GESTIÓN DE INSUMOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        // Panel derecho con usuario
        JPanel panelUsuario = new JPanel(new GridLayout(2, 1, 0, 2));
        panelUsuario.setBackground(Color.WHITE);

        JLabel lblNombre = new JLabel("Usuario: " + nombreUsuario);
        lblNombre.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel lblTipo = new JLabel("Tipo: " + tipoUsuario);
        lblTipo.setFont(new Font("Arial", Font.BOLD, 12));
        lblTipo.setHorizontalAlignment(SwingConstants.RIGHT);

        panelUsuario.add(lblNombre);
        panelUsuario.add(lblTipo);

        panel.add(lblTitulo, BorderLayout.CENTER);
        panel.add(panelUsuario, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearPanelSalida() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("Registrar salida o consumo");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Campos
        JTextField txtCodigo = crearCampo(25);
        JTextField txtCantidad = crearCampo(25);
        JTextField txtFecha = crearCampo(25);
        txtFecha.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        agregarCampoFormulario(panel, "Código:", txtCodigo, gbc, 1);
        agregarCampoFormulario(panel, "Cantidad utilizada:", txtCantidad, gbc, 2);
        agregarCampoFormulario(panel, "Fecha:", txtFecha, gbc, 3);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelBotones.setBackground(Color.WHITE);

        JButton btnRegistrar = crearBoton("Registrar", new Color(100, 180, 100));
        JButton btnVolver = crearBoton("Volver", new Color(200, 100, 100));

        btnRegistrar.addActionListener(e -> {
            registrarSalida(txtCodigo.getText(), txtCantidad.getText(), txtFecha.getText());
        });

        btnVolver.addActionListener(e -> {
            txtCodigo.setText("");
            txtCantidad.setText("");
            txtFecha.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        });

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnVolver);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 0, 0);
        panel.add(panelBotones, gbc);

        return panel;
    }

    private JPanel crearPanelInsumos() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("Registrar Insumos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Campos
        JTextField txtCodigo = crearCampo(25);
        JTextField txtNombre = crearCampo(25);
        JTextField txtCategoria = crearCampo(25);
        JTextField txtCantidad = crearCampo(25);
        JTextField txtFechaIngreso = crearCampo(25);
        txtFechaIngreso.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        JTextArea txtObservaciones = new JTextArea(3, 25);
        txtObservaciones.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtObservaciones.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollObs = new JScrollPane(txtObservaciones);

        agregarCampoFormulario(panel, "Código:", txtCodigo, gbc, 1);
        agregarCampoFormulario(panel, "Nombre:", txtNombre, gbc, 2);
        agregarCampoFormulario(panel, "Categoría:", txtCategoria, gbc, 3);
        agregarCampoFormulario(panel, "Cantidad a ingresar:", txtCantidad, gbc, 4);
        agregarCampoFormulario(panel, "Fecha Ingreso:", txtFechaIngreso, gbc, 5);
        agregarCampoFormulario(panel, "Observaciones:", scrollObs, gbc, 6);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar = crearBoton("Guardar", new Color(100, 180, 100));
        JButton btnRegresar = crearBoton("Regresar", new Color(200, 100, 100));

        btnGuardar.addActionListener(e -> {
            registrarInsumo(txtCodigo.getText(), txtNombre.getText(), txtCategoria.getText(),
                    txtCantidad.getText(), txtFechaIngreso.getText(), txtObservaciones.getText());
        });

        btnRegresar.addActionListener(e -> {
            txtCodigo.setText("");
            txtNombre.setText("");
            txtCategoria.setText("");
            txtCantidad.setText("");
            txtFechaIngreso.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            txtObservaciones.setText("");
        });

        panelBotones.add(btnGuardar);
        panelBotones.add(btnRegresar);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 0, 0);
        panel.add(panelBotones, gbc);

        return panel;
    }

    private JPanel crearPanelConsulta() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel superior con búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                "Consultar Insumos",
                0, 0, new Font("Arial", Font.BOLD, 16)
        ));

        JLabel lblCodigo = new JLabel("Ingrese el código:");
        lblCodigo.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField txtCodigoBuscar = crearCampo(20);
        JButton btnBuscar = crearBoton("Buscar", new Color(70, 130, 180));

        panelBusqueda.add(lblCodigo);
        panelBusqueda.add(txtCodigoBuscar);
        panelBusqueda.add(btnBuscar);

        // Panel de resultado
        JPanel panelResultado = new JPanel(new GridBagLayout());
        panelResultado.setBackground(Color.WHITE);
        panelResultado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.BLACK, 2),
                        "Resultado de búsqueda",
                        0, 0, new Font("Arial", Font.BOLD, 16)
                ),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblCodigoR = new JLabel("Código:");
        JLabel lblNombreR = new JLabel("Nombre:");
        JLabel lblCantidadR = new JLabel("Cantidad:");
        JLabel lblObsR = new JLabel("Observaciones:");

        JLabel lblCodigoVal = new JLabel("-");
        JLabel lblNombreVal = new JLabel("-");
        JLabel lblCantidadVal = new JLabel("-");
        JTextArea txtObsVal = new JTextArea(3, 30);
        txtObsVal.setEditable(false);
        txtObsVal.setBackground(new Color(240, 240, 240));
        txtObsVal.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollResult = new JScrollPane(txtObsVal);

        Font fuenteLabel = new Font("Arial", Font.BOLD, 14);
        Font fuenteValor = new Font("Arial", Font.PLAIN, 14);

        lblCodigoR.setFont(fuenteLabel);
        lblNombreR.setFont(fuenteLabel);
        lblCantidadR.setFont(fuenteLabel);
        lblObsR.setFont(fuenteLabel);

        lblCodigoVal.setFont(fuenteValor);
        lblNombreVal.setFont(fuenteValor);
        lblCantidadVal.setFont(fuenteValor);

        gbc.gridx = 0; gbc.gridy = 0;
        panelResultado.add(lblCodigoR, gbc);
        gbc.gridx = 1;
        panelResultado.add(lblCodigoVal, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelResultado.add(lblNombreR, gbc);
        gbc.gridx = 1;
        panelResultado.add(lblNombreVal, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelResultado.add(lblCantidadR, gbc);
        gbc.gridx = 1;
        panelResultado.add(lblCantidadVal, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panelResultado.add(lblObsR, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panelResultado.add(scrollResult, gbc);

        btnBuscar.addActionListener(e -> {
            buscarInsumo(txtCodigoBuscar.getText(), lblCodigoVal, lblNombreVal,
                    lblCantidadVal, txtObsVal);
        });

        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(panelResultado, BorderLayout.CENTER);

        return panel;
    }

    private JTextField crearCampo(int columnas) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(300, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return campo;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setPreferredSize(new Dimension(150, 38));
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        return boton;
    }

    private void agregarCampoFormulario(JPanel panel, String etiqueta, JComponent campo,
                                        GridBagConstraints gbc, int fila) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0.3;
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 0.7;
        panel.add(campo, gbc);
    }

    void conectar() {
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/Express",
                    "root",
                    "Kamila1234*"
            );
            System.out.println("Conexión exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al conectar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarInsumo(String codigo, String nombre, String categoria,
                                 String cantidad, String fecha, String observaciones) {
        if (nombre.isEmpty() || cantidad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Complete los campos obligatorios (Nombre y Cantidad)",
                    "Campos Vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Validar que cantidad sea un número
            int cant = Integer.parseInt(cantidad);

            if (cant <= 0) {
                JOptionPane.showMessageDialog(this,
                        "La cantidad debe ser mayor a 0",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String query = "INSERT INTO insumo (Nombre, Cantidad_Disponible, Categoria, Unidad_Medida) " +
                    "VALUES (?, ?, ?, 'unidad')";
            PreparedStatement pst = conexion.prepareStatement(query);
            pst.setString(1, nombre);
            pst.setInt(2, cant);
            pst.setString(3, categoria.isEmpty() ? "General" : categoria);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Insumo registrado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "La cantidad debe ser un número válido",
                    "Error en Cantidad",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al registrar en base de datos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarSalida(String codigo, String cantidad, String fecha) {
        if (codigo.isEmpty() || cantidad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Complete todos los campos",
                    "Campos Vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Verificar que hay suficiente cantidad
            String queryCheck = "SELECT Cantidad_Disponible FROM insumo WHERE Id_Insumo = ?";
            PreparedStatement pstCheck = conexion.prepareStatement(queryCheck);
            pstCheck.setInt(1, Integer.parseInt(codigo));
            ResultSet rs = pstCheck.executeQuery();

            if (rs.next()) {
                int disponible = rs.getInt("Cantidad_Disponible");
                int aSacar = Integer.parseInt(cantidad);

                if (disponible >= aSacar) {
                    String queryUpdate = "UPDATE insumo SET Cantidad_Disponible = Cantidad_Disponible - ? " +
                            "WHERE Id_Insumo = ?";
                    PreparedStatement pstUpdate = conexion.prepareStatement(queryUpdate);
                    pstUpdate.setInt(1, aSacar);
                    pstUpdate.setInt(2, Integer.parseInt(codigo));
                    pstUpdate.executeUpdate();

                    JOptionPane.showMessageDialog(this,
                            "Salida registrada exitosamente",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Cantidad insuficiente. Disponible: " + disponible,
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this,
                        "Código de insumo no encontrado",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarInsumo(String codigo, JLabel lblCodigo, JLabel lblNombre,
                              JLabel lblCantidad, JTextArea txtObs) {
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un código",
                    "Campo Vacío",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String query = "SELECT * FROM insumo WHERE Id_Insumo = ?";
            PreparedStatement pst = conexion.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(codigo));
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                lblCodigo.setText(codigo);
                lblNombre.setText(rs.getString("Nombre"));
                lblCantidad.setText(rs.getInt("Cantidad_Disponible") + " " +
                        rs.getString("Unidad_Medida"));
                txtObs.setText(rs.getString("Categoria") != null ?
                        "Categoría: " + rs.getString("Categoria") : "Sin observaciones");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Insumo no encontrado",
                        "No Encontrado",
                        JOptionPane.INFORMATION_MESSAGE);
                lblCodigo.setText("-");
                lblNombre.setText("-");
                lblCantidad.setText("-");
                txtObs.setText("");
            }

        } catch (SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Ejemplo de uso (normalmente vendrá del login)
            GestionInsumos ventana = new GestionInsumos("usuario@example.com", "Administrador", 1);
            ventana.setVisible(true);
        });
    }
}