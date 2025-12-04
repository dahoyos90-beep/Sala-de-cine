import java.util.ArrayList;

public class GestióndeReservas {

    private ArrayList<Reserva> articulos;

    public GestióndeReservas() {
        articulos = new ArrayList<>();
    }

    public void agregarItem(Reserva item) {
        articulos.add(item);
    }

    public ArrayList<Reserva> getArticulos() {
        return articulos;
    }
}
