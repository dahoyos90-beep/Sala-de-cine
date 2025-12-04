public class SalaTradicional extends Reserva {

    private boolean es2D;
    private int minutos;

    public SalaTradicional(String codigo, String nombrePelicula, double precio, boolean es2D, int minutos) {
        super(codigo, nombrePelicula, precio);
        this.es2D = es2D;
        this.minutos = minutos;
    }

    public boolean isEs2D() {
        return es2D;
    }

    public void setEs2D(boolean es2D) {
        this.es2D = es2D;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " | 2D: " + (es2D ? "Sí" : "No");
    }

    public String obtenerMinutos() {
        return " | Minutos: " + minutos + "Min";
    }
}
