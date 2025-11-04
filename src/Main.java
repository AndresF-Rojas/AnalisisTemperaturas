import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorTemperaturas gestor = new GestorTemperaturas();

        // Cargar datos desde el CSV
        List<RegistroTemperatura> datos = gestor.cargarDatos("temperaturas.csv");

        System.out.println("=== Análisis de Temperaturas ===");
        System.out.print("Ingrese la fecha inicial (dd/MM/yyyy): ");
        String inicio = sc.nextLine();
        System.out.print("Ingrese la fecha final (dd/MM/yyyy): ");
        String fin = sc.nextLine();

        // Promedio por ciudad en el rango
        Map<String, Double> promedios = gestor.promedioPorCiudad(datos, inicio, fin);
        Graficador.mostrarGrafica(promedios);

        // Ciudad más y menos calurosa
        System.out.print("\nIngrese una fecha para analizar (dd/MM/yyyy): ");
        String fecha = sc.nextLine();
        gestor.ciudadMasYMenosCalurosa(datos, fecha);

        sc.close();
    }
}
