package guerra.cartas;

// Árbol Binario simple para decisiones en guerra.
public class ArbolBinario {
    private NodoArbol raiz;

    public ArbolBinario() {
        raiz = new NodoArbol("¿Hay empate?");
        raiz.izquierda = new NodoArbol("No hay guerra");
        raiz.derecha = new NodoArbol("¿Quedan cartas?");
        raiz.derecha.izquierda = new NodoArbol("Continuar Guerra");
        raiz.derecha.derecha = new NodoArbol("Perder");
    }

    public String decidir(boolean hayEmpate, boolean quedanCartas) {
        if (!hayEmpate) return raiz.izquierda.decision;
        return quedanCartas ? raiz.derecha.izquierda.decision : raiz.derecha.derecha.decision;
    }
}