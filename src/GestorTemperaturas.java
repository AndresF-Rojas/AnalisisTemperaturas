import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GestorTemperaturas {

    // Leer CSV y devolver lista de objetos RegistroTemperatura
    public List<RegistroTemperatura> cargarDatos(String rutaArchivo) {
        try (Stream<String> lineas = Files.lines(Paths.get(rutaArchivo))) {
            return lineas
                    .skip(1) // Saltar la cabecera
                    .map(linea -> linea.split(","))
                    .map(campos -> new RegistroTemperatura(
                            campos[0],
                            campos[1],
                            Double.parseDouble(campos[2])
                    ))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    // Calcular promedio por ciudad entre dos fechas dadas
    public Map<String, Double> promedioPorCiudad(List<RegistroTemperatura> datos, String fechaInicio, String fechaFin) {
        return datos.stream()
                .filter(r -> estaEnRango(r.getFecha(), fechaInicio, fechaFin))
                .collect(Collectors.groupingBy(
                        RegistroTemperatura::getCiudad,
                        Collectors.averagingDouble(RegistroTemperatura::getTemperatura)
                ));
    }

    // Mostrar ciudad más y menos calurosa en una fecha específica
    public void ciudadMasYMenosCalurosa(List<RegistroTemperatura> datos, String fecha) {
        List<RegistroTemperatura> enFecha = datos.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .collect(Collectors.toList());

        if (enFecha.isEmpty()) {
            System.out.println("No hay datos para la fecha " + fecha);
            return;
        }

        RegistroTemperatura max = enFecha.stream()
                .max(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
                .get();

        RegistroTemperatura min = enFecha.stream()
                .min(Comparator.comparingDouble(RegistroTemperatura::getTemperatura))
                .get();

        System.out.println("\nPara la fecha " + fecha + ":");
        System.out.println("🌡 Ciudad más calurosa: " + max.getCiudad() + " (" + max.getTemperatura() + "°C)");
        System.out.println("❄ Ciudad menos calurosa: " + min.getCiudad() + " (" + min.getTemperatura() + "°C)");
    }

    // Función auxiliar: comparar fechas (dd/MM/yyyy)
    private boolean estaEnRango(String fecha, String inicio, String fin) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            Date f = sdf.parse(fecha);
            Date i = sdf.parse(inicio);
            Date fn = sdf.parse(fin);
            return !f.before(i) && !f.after(fn);
        } catch (Exception e) {
            return false;
        }
    }
}
