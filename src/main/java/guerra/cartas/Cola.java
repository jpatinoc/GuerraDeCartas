package guerra.cartas;

// Cola simple para mazos de jugadores.
public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamaño;

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (finalCola == null) {
            frente = nuevo;
        } else {
            finalCola.siguiente = nuevo;
        }
        finalCola = nuevo;
        tamaño++;
    }

    public T desencolar() {
        if (frente == null) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) finalCola = null;
        tamaño--;
        return dato;
    }

    public int getTamaño() {
        return tamaño;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }
}