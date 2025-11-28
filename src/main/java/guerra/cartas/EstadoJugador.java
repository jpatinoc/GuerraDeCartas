package guerra.cartas;

// Estado de un jugador.
public class EstadoJugador {
    String nombre;
    int cartasRestantes;
    int rondasGanadas;
    int empates;

    public EstadoJugador(String nombre) {
        this.nombre = nombre;
        this.cartasRestantes = 26;
        this.rondasGanadas = 0;
        this.empates = 0;
    }

    public void incrementarRondasGanadas() {
        rondasGanadas++;
    }

    public void incrementarEmpates() {
        empates++;
    }

    @Override
    public String toString() {
        return nombre + " tiene " + cartasRestantes + " cartas";
    }
}