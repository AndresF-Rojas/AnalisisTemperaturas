import java.util.Map;
import javax.swing.*;
import java.awt.*;

public class Graficador extends JPanel {
    private Map<String, Double> promedios;

    public Graficador(Map<String, Double> promedios) {
        this.promedios = promedios;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int x = 50;
        int anchoBarra = 60;
        int maxAltura = 200;

        double maxTemp = promedios.values().stream()
                .mapToDouble(Double::doubleValue)
                .max()
                .orElse(1);

        for (Map.Entry<String, Double> entry : promedios.entrySet()) {
            double valor = entry.getValue();
            int altura = (int) ((valor / maxTemp) * maxAltura);

            g2.setColor(new Color(70, 130, 180)); // color azul de las barras
            g2.fillRect(x, 300 - altura, anchoBarra, altura);

            g2.setColor(Color.BLACK);
            g2.drawString(entry.getKey(), x + 10, 320);
            g2.drawString(String.format("%.1f°C", valor), x + 10, 290 - altura);

            x += 100;
        }

        g2.setColor(Color.BLACK);
        g2.drawString("Temperatura promedio por ciudad", 80, 30);
    }

    public static void mostrarGrafica(Map<String, Double> promedios) {
        JFrame ventana = new JFrame("Gráfica de Temperaturas");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(600, 400);
        ventana.add(new Graficador(promedios));
        ventana.setVisible(true);
    }
}
