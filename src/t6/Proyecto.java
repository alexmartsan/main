package t6;

public class Proyecto {
    private String descripcion;
    private int duracion;
    private int sueldoDiario;

    public Proyecto(String descripcion, int duracion, int sueldoDiario) {
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.sueldoDiario = sueldoDiario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getSueldoDiario() {
        return sueldoDiario;
    }

    public void setSueldoDiario(int sueldoDiario) {
        this.sueldoDiario = sueldoDiario;
    }

    public int sueldoTotal(){
        int sueldoTotal = sueldoDiario*duracion;
        return sueldoTotal;
    }
}
