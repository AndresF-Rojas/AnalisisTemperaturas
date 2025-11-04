import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.io.File;

public class VistaTemperaturas extends JFrame {

    private JTextField campoRuta, campoInicio, campoFin, campoFechaAnalisis;
    private JButton botonCargar, botonAnalizar;
    private JPanel panelGrafica;
    private GestorTemperaturas gestor;
    private java.util.List<RegistroTemperatura> datos;

    public VistaTemperaturas() {
        super("Análisis de Temperaturas");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setLayout(new BorderLayout());

        gestor = new GestorTemperaturas();

        // Panel superior con controles 
        JPanel panelControles = new JPanel(new GridLayout(3, 3, 10, 10));

        campoRuta = new JTextField("temperaturas.csv");
        JButton botonExaminar = new JButton("Examinar");
        campoInicio = new JTextField("01/01/2023");
        campoFin = new JTextField("05/01/2023");
        campoFechaAnalisis = new JTextField("03/01/2023");

        botonCargar = new JButton("Generar gráfica");
        botonAnalizar = new JButton("Analizar día");

        panelControles.add(new JLabel("Archivo CSV:"));
        panelControles.add(campoRuta);
        panelControles.add(botonExaminar);

        panelControles.add(new JLabel("Fecha inicial (dd/MM/yyyy):"));
        panelControles.add(campoInicio);
        panelControles.add(new JLabel("Fecha final (dd/MM/yyyy):"));
        panelControles.add(campoFin);
        panelControles.add(botonCargar);

        panelControles.add(new JLabel("Fecha para análisis:"));
        panelControles.add(campoFechaAnalisis);
        panelControles.add(botonAnalizar);

        this.add(panelControles, BorderLayout.NORTH);

        //Panel central para la gráfica
        panelGrafica = new JPanel(new BorderLayout());
        this.add(panelGrafica, BorderLayout.CENTER);

        // Eventos
        botonExaminar.addActionListener(e -> seleccionarArchivo());
        botonCargar.addActionListener(e -> generarGrafica());
        botonAnalizar.addActionListener(e -> analizarDia());

        this.setVisible(true);
    }

    private void seleccionarArchivo() {
        JFileChooser fileChooser = new JFileChooser();
        int resultado = fileChooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            campoRuta.setText(archivo.getAbsolutePath());
        }
    }

    private void generarGrafica() {
        try {
            datos = gestor.cargarDatos(campoRuta.getText());
            if (datos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se pudieron cargar los datos.");
                return;
            }

            String inicio = campoInicio.getText();
            String fin = campoFin.getText();
            Map<String, Double> promedios = gestor.promedioPorCiudad(datos, inicio, fin);

            // Crear el gráfico y mostrarlo dentro del panel
            panelGrafica.removeAll();
            panelGrafica.add(new Graficador(promedios), BorderLayout.CENTER);
            panelGrafica.revalidate();
            panelGrafica.repaint();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

private void analizarDia() {
    if (datos == null || datos.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Primero cargue el archivo CSV.");
        return;
    }

    String fecha = campoFechaAnalisis.getText();
    List<RegistroTemperatura> enFecha = datos.stream()
            .filter(r -> r.getFecha().equals(fecha))
            .toList();

    if (enFecha.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No hay datos para la fecha " + fecha);
        return;
    }

    RegistroTemperatura max = enFecha.stream()
            .max(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
            .get();

    RegistroTemperatura min = enFecha.stream()
            .min(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
            .get();

    String mensaje = "Fecha: " + fecha
            + "\nCiudad más calurosa: " + max.getCiudad() + " (" + max.getTemperatura() + "°C)"
            + "\nCiudad menos calurosa: " + min.getCiudad() + " (" + min.getTemperatura() + "°C)";

    JOptionPane.showMessageDialog(this, mensaje, "Resultado del análisis", JOptionPane.INFORMATION_MESSAGE);
}


    public static void main(String[] args) {
        SwingUtilities.invokeLater(VistaTemperaturas::new);
    }
}
