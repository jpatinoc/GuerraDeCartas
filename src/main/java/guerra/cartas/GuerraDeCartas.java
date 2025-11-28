package guerra.cartas;

import java.util.Scanner;

// Clase principal del juego
public class GuerraDeCartas {
    private final ListaEnlazada<Carta> baraja;
    private final Jugador jugador1;
    private final Jugador jugador2;
    private final TablaHash estados;
    private final Pila<Carta> historial;
    private final ArbolBinario arbolDecision;
    private int ronda;

    public GuerraDeCartas(String nombreJugador1, String nombreJugador2) {
        baraja = new ListaEnlazada<>();
        jugador1 = new Jugador(nombreJugador1);
        jugador2 = new Jugador(nombreJugador2);
        estados = new TablaHash(10);
        historial = new Pila<>();
        arbolDecision = new ArbolBinario();
        ronda = 1;
        inicializarBaraja();
        baraja.barajar();
        repartirCartas();
        estados.insertar(new EstadoJugador(nombreJugador1));
        estados.insertar(new EstadoJugador(nombreJugador2));
    }

    private void inicializarBaraja() {
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        for (String palo : palos) {
            for (int valor = 2; valor <= 14; valor++) {
                baraja.agregar(new Carta(palo, valor));
            }
        }
    }

    private void repartirCartas() {
        boolean turno = true;
        while (!baraja.estaVacia()) {
            Carta carta = baraja.removerPrimero();
            if (turno) {
                jugador1.agregarCarta(carta);
            } else {
                jugador2.agregarCarta(carta);
            }
            turno = !turno;
        }
    }

    private void jugarRonda() {
        System.out.println("--- Ronda " + ronda + " ---");
        Carta carta1 = jugador1.jugarCarta();
        Carta carta2 = jugador2.jugarCarta();

        System.out.println(jugador1.nombre + " juega: " + carta1);
        System.out.println(jugador2.nombre + " juega: " + carta2);

        historial.apilar(carta1);
        historial.apilar(carta2);

        if (carta1.getValor() > carta2.getValor()) {
            System.out.println("Ganador: " + jugador1.nombre);
            jugador1.agregarCarta(carta1);
            jugador1.agregarCarta(carta2);
            actualizarEstado(jugador1.nombre, true, false);
        } else if (carta2.getValor() > carta1.getValor()) {
            System.out.println("Ganador: " + jugador2.nombre);
            jugador2.agregarCarta(carta1);
            jugador2.agregarCarta(carta2);
            actualizarEstado(jugador2.nombre, true, false);
        } else {
            System.out.println("Empate! Se inicia la guerra...");
            manejarGuerra(carta1, carta2);
        }

        actualizarCartasRestantes();
        mostrarEstado();
        ronda++;
    }

    private void manejarGuerra(Carta carta1, Carta carta2) {
        boolean j1Puede = jugador1.cartasRestantes() >= 2;
        boolean j2Puede = jugador2.cartasRestantes() >= 2;

        if (!j1Puede) {
            System.out.println(jugador1.nombre + " no tiene suficientes cartas. " + jugador2.nombre + " gana.");
            jugador2.agregarCarta(carta1);
            jugador2.agregarCarta(carta2);
            actualizarEstado(jugador2.nombre, true, false);
            return;
        }
        if (!j2Puede) {
            System.out.println(jugador2.nombre + " no tiene suficientes cartas. " + jugador1.nombre + " gana.");
            jugador1.agregarCarta(carta1);
            jugador1.agregarCarta(carta2);
            actualizarEstado(jugador1.nombre, true, false);
            return;
        }

        Carta bocaAbajo1 = jugador1.jugarCarta();
        Carta bocaArriba1 = jugador1.jugarCarta();
        Carta bocaAbajo2 = jugador2.jugarCarta();
        Carta bocaArriba2 = jugador2.jugarCarta();

        System.out.println("Ambos colocan una carta boca abajo.");
        System.out.println(jugador1.nombre + " coloca: " + bocaArriba1 + " (boca arriba)");
        System.out.println(jugador2.nombre + " coloca: " + bocaArriba2 + " (boca arriba)");

        historial.apilar(bocaAbajo1);
        historial.apilar(bocaArriba1);
        historial.apilar(bocaAbajo2);
        historial.apilar(bocaArriba2);

        if (bocaArriba1.getValor() > bocaArriba2.getValor()) {
            System.out.println("Ganador de la guerra: " + jugador1.nombre);
            jugador1.agregarCarta(carta1);
            jugador1.agregarCarta(carta2);
            jugador1.agregarCarta(bocaAbajo1);
            jugador1.agregarCarta(bocaArriba1);
            jugador1.agregarCarta(bocaAbajo2);
            jugador1.agregarCarta(bocaArriba2);
            actualizarEstado(jugador1.nombre, true, false);
        } else if (bocaArriba2.getValor() > bocaArriba1.getValor()) {
            System.out.println("Ganador de la guerra: " + jugador2.nombre);
            jugador2.agregarCarta(carta1);
            jugador2.agregarCarta(carta2);
            jugador2.agregarCarta(bocaAbajo1);
            jugador2.agregarCarta(bocaArriba1);
            jugador2.agregarCarta(bocaAbajo2);
            jugador2.agregarCarta(bocaArriba2);
            actualizarEstado(jugador2.nombre, true, false);
        } else {
            // Otro empate, asumir que el primero gana
            System.out.println("Otro empate en guerra. " + jugador1.nombre + " gana por defecto.");
            jugador1.agregarCarta(carta1);
            jugador1.agregarCarta(carta2);
            jugador1.agregarCarta(bocaAbajo1);
            jugador1.agregarCarta(bocaArriba1);
            jugador1.agregarCarta(bocaAbajo2);
            jugador1.agregarCarta(bocaArriba2);
            actualizarEstado(jugador1.nombre, true, false);
        }
    }

    private void actualizarEstado(String nombre, boolean gano, boolean empate) {
        EstadoJugador estado = estados.buscar(nombre);
        if (gano) estado.incrementarRondasGanadas();
        if (empate) estado.incrementarEmpates();
    }

    private void actualizarCartasRestantes() {
        estados.buscar(jugador1.nombre).cartasRestantes = jugador1.cartasRestantes();
        estados.buscar(jugador2.nombre).cartasRestantes = jugador2.cartasRestantes();
    }

    private void mostrarEstado() {
        System.out.println("--- Estado actual ---");
        System.out.println(estados.buscar(jugador1.nombre));
        System.out.println(estados.buscar(jugador2.nombre));
        System.out.println("Presione Enter para continuar...");
    }

    public void jugar() {
        Scanner scanner = new Scanner(System.in);
        while (jugador1.tieneCartas() && jugador2.tieneCartas()) {
            jugarRonda();
            scanner.nextLine(); // Esperar Enter
        }
        System.out.println("Juego terminado. Ganador: " + (jugador1.tieneCartas() ? jugador1.nombre : jugador2.nombre));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido a Guerra de Cartas 🛡️");
        System.out.print("Ingrese nombre del Jugador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Ingrese nombre del Jugador 2: ");
        String nombre2 = scanner.nextLine();
        GuerraDeCartas juego = new GuerraDeCartas(nombre1, nombre2);
        juego.jugar();
    }
}