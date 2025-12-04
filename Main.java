import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        GestióndeReservas menu = new GestióndeReservas();

        Reserva sala2D1 = new SalaTradicional("001", "El Padrino", 5000, true, 120);
        Reserva sala2D2 = new SalaTradicional("002", "Vengadores", 5000, true, 120);
        Reserva sala3D1 = new Sala3D("003", "Tormenta", 10000, 1500);
        Reserva sala3D2 = new Sala3D("004", "Pokemon", 10000, 1500);

        menu.agregarItem(sala2D1);
        menu.agregarItem(sala2D2);
        menu.agregarItem(sala3D1);
        menu.agregarItem(sala3D2);

        mostrarItems(menu.getArticulos());
        calcularPrecioTotal(menu.getArticulos());
    }

    public static void mostrarItems(ArrayList<Reserva> articulos) {
        for (Reserva item : articulos) {
            System.out.println(item.obtenerDetalles());
        }
    }

    public static void calcularPrecioTotal(ArrayList<Reserva> articulos) {
        double totalPrecios = 0;
        for (Reserva item : articulos) {
            totalPrecios += item.getPrecio() + item.getLentes3D();
        }
        System.out.println("El precio total es de: $" + String.format("%.0f", totalPrecios));
    }
}
