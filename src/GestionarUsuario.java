import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class GestionarUsuario extends JFrame {
    private JPanel panelPrincipal;
    private JTextField txtNombreCompleto;
    private JTextField txtCorreo;
    private JTextField txtIdentificacion;
    private JTextField txtTelefono;
    private JPasswordField txtContrasena;
    private JPasswordField txtConfirmarContrasena;
    private JComboBox<String> comboTipoUsuario;
    private JButton btnVolverPanel;
    private JButton btnGuardarCambios;
    private JButton btnEliminarCuenta;

    Connection conexion;

    public GestionarUsuario() {
        inicializarComponentes();

        // Configurar ventana
        setTitle("Gestionar Usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(panelPrincipal);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);

        // Listeners de botones
        btnVolverPanel.addActionListener(e -> volverAlPanel());
        btnGuardarCambios.addActionListener(e -> guardarCambios());
        btnEliminarCuenta.addActionListener(e -> eliminarCuenta());
    }

    private void inicializarComponentes() {
        // Panel principal
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBackground(Color.WHITE);

        // Panel del título con círculos de colores
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(Color.WHITE);
        panelTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblTitulo = new JLabel("Gestionar Usuario");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        // Panel de círculos de colores (decorativo)
        JPanel panelCirculos = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        panelCirculos.setBackground(Color.WHITE);
        panelCirculos.add(crearCirculo(new Color(100, 200, 100)));
        panelCirculos.add(crearCirculo(new Color(255, 200, 100)));
        panelCirculos.add(crearCirculo(new Color(255, 100, 100)));

        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        panelTitulo.add(panelCirculos, BorderLayout.EAST);

        // Panel central con formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(50, 50, 50, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Crear campos del formulario
        txtNombreCompleto = crearCampoTexto();
        txtCorreo = crearCampoTexto();
        txtIdentificacion = crearCampoTexto();
        txtTelefono = crearCampoTexto();
        txtContrasena = crearCampoPassword();
        txtConfirmarContrasena = crearCampoPassword();

        comboTipoUsuario = new JComboBox<>(new String[]{"Administrador", "Empleado"});
        comboTipoUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        comboTipoUsuario.setPreferredSize(new Dimension(350, 35));
        comboTipoUsuario.setBackground(Color.WHITE);
        comboTipoUsuario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Agregar campos al formulario
        agregarCampo(panelFormulario, "Nombre Completo:", txtNombreCompleto, gbc, 0);
        agregarCampo(panelFormulario, "Correo Electrónico:", txtCorreo, gbc, 1);
        agregarCampo(panelFormulario, "Identificación:", txtIdentificacion, gbc, 2);
        agregarCampo(panelFormulario, "Teléfono:", txtTelefono, gbc, 3);
        agregarCampo(panelFormulario, "Tipo de Usuario:", comboTipoUsuario, gbc, 4);
        agregarCampo(panelFormulario, "Contraseña:", txtContrasena, gbc, 5);
        agregarCampo(panelFormulario, "Confirmar Contraseña:", txtConfirmarContrasena, gbc, 6);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        btnVolverPanel = crearBoton("Volver al panel principal", new Color(150, 150, 150));
        btnGuardarCambios = crearBoton("Guardar Cambios", new Color(100, 180, 100));
        btnEliminarCuenta = crearBoton("Eliminar Cuenta", new Color(220, 100, 100));

        panelBotones.add(btnVolverPanel);
        panelBotones.add(btnGuardarCambios);
        panelBotones.add(btnEliminarCuenta);

        // Agregar todo al panel principal
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
    }

    private JPanel crearCirculo(Color color) {
        JPanel circulo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(color);
                g2d.fillOval(0, 0, 20, 20);
            }
        };
        circulo.setPreferredSize(new Dimension(20, 20));
        circulo.setOpaque(false);
        return circulo;
    }

    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField(30);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(350, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return campo;
    }

    private JPasswordField crearCampoPassword() {
        JPasswordField campo = new JPasswordField(30);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(350, 35));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        return campo;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setPreferredSize(new Dimension(200, 40));
        boton.setBackground(color);
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setBorderPainted(true);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        return boton;
    }

    private void agregarCampo(JPanel panel, String etiqueta, JComponent campo, GridBagConstraints gbc, int fila) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0.35;
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 0.65;
        panel.add(campo, gbc);
    }

    void conectar() {
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/Express",
                    "root",
                    "Kamila1234*"
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al conectar a la base de datos:\n" + e.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void volverAlPanel() {
        dispose();
    }

    private void guardarCambios() {
        // Validar campos vacíos
        if (txtNombreCompleto.getText().trim().isEmpty() ||
                txtCorreo.getText().trim().isEmpty() ||
                txtIdentificacion.getText().trim().isEmpty() ||
                txtTelefono.getText().trim().isEmpty() ||
                String.valueOf(txtContrasena.getPassword()).trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Por favor complete todos los campos",
                    "Campos Vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validar formato de correo
        String correo = txtCorreo.getText().trim();
        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese un correo válido",
                    "Correo Inválido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validar que las contraseñas coincidan
        String contrasena = String.valueOf(txtContrasena.getPassword());
        String confirmar = String.valueOf(txtConfirmarContrasena.getPassword());

        if (!contrasena.equals(confirmar)) {
            JOptionPane.showMessageDialog(this,
                    "Las contraseñas no coinciden",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        conectar();

        if (conexion == null) {
            return;
        }

        try {
            String nombreCompleto = txtNombreCompleto.getText().trim();
            String[] partes = nombreCompleto.split(" ", 2);
            String nombre = partes[0];
            String apellido = partes.length > 1 ? partes[1] : "";

            String identificacion = txtIdentificacion.getText().trim();
            String telefono = txtTelefono.getText().trim();

            // Obtener tipo de usuario del ComboBox
            int indiceSeleccionado = comboTipoUsuario.getSelectedIndex();
            String tipoUsuario;
            if (indiceSeleccionado == 0) {
                tipoUsuario = "Administrador";
            } else {
                tipoUsuario = "Empleado";
            }

            // Query usando el orden exacto de tu tabla
            String query = "INSERT INTO usuario (Nombre, Apellido, Tipo_Usuario, Contraseña, Correo, Identificacion, Telefono) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conexion.prepareStatement(query);
            pst.setString(1, nombre);
            pst.setString(2, apellido);
            pst.setString(3, tipoUsuario);
            pst.setString(4, contrasena);
            pst.setString(5, correo);
            pst.setString(6, identificacion);
            pst.setString(7, telefono);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Usuario registrado exitosamente\n\n" +
                            "Tipo: " + tipoUsuario + "\n" +
                            "Para iniciar sesión usa tu correo: " + correo,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            limpiarCampos();

            pst.close();
            conexion.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void eliminarCuenta() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de que desea eliminar su cuenta?\nEsta acción no se puede deshacer.",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this,
                    "Funcionalidad de eliminación aún no implementada",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtNombreCompleto.setText("");
        txtCorreo.setText("");
        txtIdentificacion.setText("");
        txtTelefono.setText("");
        comboTipoUsuario.setSelectedIndex(0);
        txtContrasena.setText("");
        txtConfirmarContrasena.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestionarUsuario ventana = new GestionarUsuario();
            ventana.setVisible(true);
        });
    }
}