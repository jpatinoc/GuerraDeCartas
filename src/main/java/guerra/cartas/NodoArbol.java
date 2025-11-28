package guerra.cartas;

// Nodo para Árbol Binario.
public class NodoArbol {
    String decision;
    NodoArbol izquierda;
    NodoArbol derecha;

    public NodoArbol(String decision) {
        this.decision = decision;
    }
}