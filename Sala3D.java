public class Sala3D extends Reserva {

    private double Lentes3D;

    public Sala3D(String id, String nombre, double precio, double Lentes3D) {
        super(id, nombre, precio);
        this.Lentes3D = Lentes3D;
    }

    public double getLentes3D() {
        return Lentes3D;
    }

    public void setLentes3D(double Lentes3D) {
        this.Lentes3D = Lentes3D;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " | Lentes: " + Lentes3D;
    }
}
