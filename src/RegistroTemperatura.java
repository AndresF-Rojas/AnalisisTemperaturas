public class RegistroTemperatura {
    private String ciudad;
    private String fecha;
    private double temperatura;

    public RegistroTemperatura(String ciudad, String fecha, double temperatura) {
        this.ciudad = ciudad;
        this.fecha = fecha;
        this.temperatura = temperatura;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getFecha() {
        return fecha;
    }

    public double getTemperatura() {
        return temperatura;
    }

    @Override
    public String toString() {
        return ciudad + " (" + fecha + "): " + temperatura + "°C";
    }
}
