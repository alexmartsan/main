package t6;

public class Casa {

    private double metrosCuadrados;
    private boolean jardin;

    public Casa(double metrosCuadrados, boolean jardin) {
        this.metrosCuadrados = metrosCuadrados;
        this.jardin = jardin;
    }

    public double precio(double m2, boolean jardin) {
        double pr = m2 * 1000;
        if (jardin) {
            pr = pr + 5000;
        }
        return pr;
    }

    public double getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public void setMetrosCuadrados(double metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public boolean isJardin() {
        return jardin;
    }

    public void setJardin(boolean jardin) {
        this.jardin = jardin;
    }
}
