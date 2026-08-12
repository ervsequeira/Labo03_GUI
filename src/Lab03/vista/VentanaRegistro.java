// Indica que esta clase reside dentro del paquete 'vista'
package Lab03.vista;

// Importa la clase Estudiante del paquete modelo para poder crear objetos con los datos ingresados
import Lab03.modelo.Estudiante;

// Importa todas las herramientas gráficas de Swing (JFrame, JPanel, JLabel, JTextField, JButton, etc.)
import javax.swing.*;

// Importa las herramientas AWT para maquetar contenedores, tipografías y colores (BorderLayout, Font, etc.)
import java.awt.*;

// extend JFrame indica que esta clase Hereda de ventana grafica y adquiere todos sus poderes
public class VentanaRegistro extends JFrame {
    // declaracion de cajas de texto para escribir en ellas, privadas para proteger la referencia.
    private JTextField txtCarnet;
    private JTextField txtNombre;
    private JTextField txtCarrera;

    // declaracion de botones interactivos.
    private JButton btnGuardar; // procesar e inscribir al estudiante
    private JButton btnLimpiar; // borrar las cajas de texto

    // Constructor de la ventana, aqui se configura y construye toda la interfaz en new VentanaRegistro();
    public VentanaRegistro() {
        setTitle("Sistema de Gestion de Estudiantes - UNA");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel lblTitulo = new JLabel("Registro de Gestion de Estudiantes", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Nunito", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(200, 16, 46));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 8, 8));
        panelFormulario.add(new JLabel("Carnet:"));
        txtCarnet = new JTextField();
        panelFormulario.add(txtCarnet);
        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField();
        panelFormulario.add(txtCarrera);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnLimpiar = new JButton("Limpiar");
        panelBotones.add(btnLimpiar);
        btnGuardar = new JButton("Guardar");
        panelBotones.add(btnGuardar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> {
            String carnet = txtCarnet.getText();
            String nombre = txtNombre.getText();
            String carrera = txtCarrera.getText();

            if (carnet.isEmpty() || nombre.isEmpty() || carrera.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor complete todos los campos.",
                        "Campos Incompletos",
                        JOptionPane.WARNING_MESSAGE);

            } else {

                // Si todos los datos están completos, crea el objeto Estudiante en la capa de modelo
                Estudiante nuevo = new Estudiante(carnet, nombre, carrera);

                // Muestra una ventana emergente informativa confirmando la creación exitosa del estudiante
                JOptionPane.showMessageDialog(this,
                        "Estudiante registrado con éxito:\n" + nuevo.toString(),
                        "Registro Exitoso",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });


        // Conecta un oyente de clics al botón 'Limpiar'
        btnLimpiar.addActionListener(e -> {

            // Blanquea el texto dentro de la caja del carnet
            txtCarnet.setText("");

            // Blanquea el texto dentro de la caja del nombre
            txtNombre.setText("");

            // Blanquea el texto dentro de la caja de la carrera
            txtCarrera.setText("");
        });


        // Ensambla el panel principal ya construido para que sea el contenido visible de esta ventana 'JFrame'
        this.add(panelPrincipal);
    }
}

