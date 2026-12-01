package t6;

public class Planeta {
    private double añosLuz;

    public Planeta(double añosLuz) {
        this.añosLuz = añosLuz;
    }

    public double getAñosLuz() {
        return añosLuz;
    }

    public void setAñosLuz(double añosLuz) {
        this.añosLuz = añosLuz;
    }

    public double tiempoDeViaje() {
        double tiempoDeViaje = añosLuz / 10;
        return tiempoDeViaje;
    }

}
