package t6;

public class Pais {
    private String nombre;
    private long poblacion;
    private double pib;

    public Pais(String nombre, long poblacion, double pib) {
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.pib = pib;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String val) {
        nombre = val;
    }

    public long getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(long val) {
        poblacion = val;
    }

    public double getPib() {
        return pib;
    }

    public void setPib(double val) {
        pib = val;
    }

    public double pibPerCapita() {
        double pibPercapita = pib / poblacion;
        return pibPercapita;
    }
}
