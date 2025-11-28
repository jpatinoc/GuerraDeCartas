package guerra.cartas;

// Lista Enlazada simple para la baraja.
public class ListaEnlazada<T> {
    Nodo<T> cabeza;
    private int tamaño;

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public T removerPrimero() {
        if (cabeza == null) return null;
        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        tamaño--;
        return dato;
    }

    public void barajar() {
        // Barajar simple intercambiando aleatoriamente
        if (tamaño <= 1) return;
        Nodo<T> actual = cabeza;
        for (int i = 0; i < tamaño; i++) {
            Nodo<T> swap = cabeza;
            for (int j = 0; j < (int)(Math.random() * tamaño); j++) {
                if (swap.siguiente != null) swap = swap.siguiente;
            }
            T temp = actual.dato;
            actual.dato = swap.dato;
            swap.dato = temp;
            actual = actual.siguiente;
        }
    }

    public int getTamaño() {
        return tamaño;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }
}