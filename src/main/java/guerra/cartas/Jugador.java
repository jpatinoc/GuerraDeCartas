package guerra.cartas;

// Clase Jugador.
public class Jugador {
    String nombre;
    Cola<Carta> mazo;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mazo = new Cola<>();
    }

    public void agregarCarta(Carta carta) {
        mazo.encolar(carta);
    }

    public Carta jugarCarta() {
        return mazo.desencolar();
    }

    public boolean tieneCartas() {
        return !mazo.estaVacia();
    }

    public int cartasRestantes() {
        return mazo.getTamaño();
    }
}