public class Reserva {

    private String codigo;
    private String nombrePelicula;
    private double precio;
    private double Lentes3D;

    public Reserva(String codigo, String nombrePelicula, double precio) {
        this.codigo = codigo;
        this.nombrePelicula = nombrePelicula;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombrePelicula() {
        return nombrePelicula;
    }

    public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getLentes3D() {
        return Lentes3D;
    }

    public void setLentes3D(double Lentes3D) {
        this.Lentes3D = Lentes3D;
    }

    public String obtenerDetalles() {
        return "ID: " + codigo + " | Pelicula: " + nombrePelicula + " | Precio: $" + String.format("%.0f", precio);
    }
}