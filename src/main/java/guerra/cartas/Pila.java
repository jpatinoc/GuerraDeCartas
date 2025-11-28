package guerra.cartas;

// Pila simple para historial.
public class Pila<T> {
    private Nodo<T> tope;
    private int tamaño;

    public void apilar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamaño++;
    }

    public T desapilar() {
        if (tope == null) return null;
        T dato = tope.dato;
        tope = tope.siguiente;
        tamaño--;
        return dato;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }
}