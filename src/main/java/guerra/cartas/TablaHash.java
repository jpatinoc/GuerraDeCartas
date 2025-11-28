package guerra.cartas;

// Tabla Hash simple con array de listas.
public class TablaHash {
    private ListaEnlazada<EstadoJugador>[] tabla;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public TablaHash(int capacidad) {
        this.capacidad = capacidad;
        tabla = new ListaEnlazada[capacidad];
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new ListaEnlazada<>();
        }
        
    }

    private int hash(String clave) {
        return Math.abs(clave.hashCode()) % capacidad;
    }

    public void insertar(EstadoJugador estado) {
        int indice = hash(estado.nombre);
        tabla[indice].agregar(estado);
    }

    public EstadoJugador buscar(String nombre) {
        int indice = hash(nombre);
        Nodo<EstadoJugador> actual = tabla[indice].cabeza;
        while (actual != null) {
            if (actual.dato.nombre.equals(nombre)) return actual.dato;
            actual = actual.siguiente;
        }
        return null;
    }
}