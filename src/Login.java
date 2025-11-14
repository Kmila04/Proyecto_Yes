import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {
    private JPanel panelPrincipal;
    private JTextField textUsuario;
    private JPasswordField textPass;
    private JButton ingresarBoton;
    private JButton crearUsuarioBoton;

    Connection conexion;
    Statement st;
    ResultSet rs;

    public Login(){
        inicializarComponentes();

        setTitle("Login - Sistema");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panelPrincipal);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);

        ingresarBoton.addActionListener(e -> validarUsuario());
        textPass.addActionListener(e -> validarUsuario());
    }

    private void inicializarComponentes() {
        // Panel principal
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelPrincipal.setPreferredSize(new Dimension(700, 400));
        panelPrincipal.setBackground(Color.WHITE);

        // Panel del título con círculos de colores
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(Color.WHITE);
        panelTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblTitulo = new JLabel("EXPRESS DELIVERY");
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
                BorderFactory.createEmptyBorder(40, 50, 50, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Subtítulo
        JLabel lblBienvenida = new JLabel("BIENVENIDOS A NUESTRA PÁGINA");
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        lblBienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0);
        panelFormulario.add(lblBienvenida, gbc);

        // Resetear insets para los campos
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.gridwidth = 1;

        // Crear campos del formulario
        textUsuario = crearCampoTexto();
        textPass = crearCampoPassword();

        // Agregar campos al formulario
        agregarCampo(panelFormulario, "Correo Electronico:", textUsuario, gbc, 1);
        agregarCampo(panelFormulario, "Contraseña:", textPass, gbc, 2);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        ingresarBoton = crearBoton("Iniciar sesión", new Color(70, 130, 180));
        crearUsuarioBoton = crearBoton("Registrar usuario", new Color(100, 180, 100));

        // Agregar listener al botón de gestionar usuario
        crearUsuarioBoton.addActionListener(e -> {
            GestionarUsuario ventana = new GestionarUsuario();
            ventana.setVisible(true);
        });

        panelBotones.add(ingresarBoton);
        panelBotones.add(crearUsuarioBoton);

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
        boton.setFont(new Font("Arial", Font.BOLD, 13));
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

    void conectar(){
        try{
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/Express",
                    "root",
                    "Kamila1234*"
            );
            System.out.println("Conexión exitosa a la base de datos");
        }catch (SQLException e){
            JOptionPane.showMessageDialog(this,
                    "Error al conectar a la base de datos:\n" + e.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    void validarUsuario(){
        String correo = textUsuario.getText().trim();
        String pass = String.valueOf(textPass.getPassword()).trim();

        if(correo.isEmpty()){
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese su correo",
                    "Campo Vacío",
                    JOptionPane.WARNING_MESSAGE);
            textUsuario.requestFocus();
            return;
        }

        if(pass.isEmpty()){
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese una contraseña",
                    "Campo Vacío",
                    JOptionPane.WARNING_MESSAGE);
            textPass.requestFocus();
            return;
        }

        conectar();

        if(conexion == null){
            JOptionPane.showMessageDialog(this,
                    "No se pudo establecer conexión con la base de datos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try{
            String query = "SELECT * FROM usuario WHERE Correo = ? AND Contraseña = ?";
            PreparedStatement pst = conexion.prepareStatement(query);
            pst.setString(1, correo);
            pst.setString(2, pass);

            rs = pst.executeQuery();

            if(rs.next()){
                JOptionPane.showMessageDialog(this,
                        "¡Bienvenido " + correo + "!",
                        "Acceso Concedido",
                        JOptionPane.INFORMATION_MESSAGE);

                Emergente enlace = new Emergente();
                enlace.mostrarVentanaEmergente();

                dispose();
            }else{
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos",
                        "Acceso Denegado",
                        JOptionPane.ERROR_MESSAGE);
                textPass.setText("");
                textUsuario.requestFocus();
            }

            rs.close();
            pst.close();
            conexion.close();

        }catch (SQLException e){
            JOptionPane.showMessageDialog(this,
                    "Error al validar usuario:\n" + e.getMessage(),
                    "Error de Base de Datos",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            Login login = new Login();
            login.setVisible(true);
        });
    }
}