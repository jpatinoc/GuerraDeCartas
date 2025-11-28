package guerra.cartas;

// Clase para representar una carta con palo y valor.
public class Carta {
    private String palo;
    private int valor;

    public Carta(String palo, int valor) {
        this.palo = palo;
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        String nombre = (valor == 11) ? "J" : (valor == 12) ? "Q" : (valor == 13) ? "K" : (valor == 14) ? "A" : String.valueOf(valor);
        return nombre + " de " + palo;
    }
}