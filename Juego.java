import java.util.Scanner;

public class Juego {
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador turnoActual;
    private Tablero tablero;
    private boolean partidaActiva;

    public Juego(String nombreJugador1, String nombreJugador2, int tamanoTablero) {
        this.jugador1 = new Jugador(nombreJugador1);
        this.jugador2 = new Jugador(nombreJugador2);
        this.turnoActual = jugador1;
        this.tablero = new Tablero(tamanoTablero);
        this.partidaActiva = true;
        this.tablero.inicializar();
    }

    public void iniciarPartida() {
        Scanner scanner = new Scanner(System.in);

        while (partidaActiva) {
            System.out.println("\n========= TURNO DE: " + turnoActual.getNombre() + " =========");
            System.out.println("Puntaje: " + jugador1.getNombre() + ": " + jugador1.getPuntaje() + 
                              " | " + jugador2.getNombre() + ": " + jugador2.getPuntaje());
            tablero.mostrarTablero();

            int fila1 = -1, col1 = -1, fila2 = -1, col2 = -1;

            while (true) {
                try {
                    System.out.println("Selecciona la primera ficha (fila y columna, ej: 0 1):");
                    fila1 = scanner.nextInt();
                    col1 = scanner.nextInt();
                    if (tablero.validarSeleccion(fila1, col1)) {
                        break;
                    } else {
                        System.out.println("Coordenadas inválidas. Intenta de nuevo.");
                    }
                } catch (Exception e) {
                    System.out.println("Entrada inválida. Por favor, ingresa números enteros.");
                    scanner.next(); // Limpiar el buffer
                }
            }

            while (true) {
                try {
                    System.out.println("Selecciona la segunda ficha (fila y columna, ej: 2 3):");
                    fila2 = scanner.nextInt();
                    col2 = scanner.nextInt();
                    if (tablero.validarSeleccion(fila2, col2) && !(fila1 == fila2 && col1 == col2)) {
                        break;
                    } else {
                        System.out.println("Coordenadas inválidas o repetidas. Intenta de nuevo.");
                    }
                } catch (Exception e) {
                    System.out.println("Entrada inválida. Por favor, ingresa números enteros.");
                    scanner.next(); // Limpiar el buffer
                }
            }

            jugarTurno(fila1, col1, fila2, col2);
        }

        scanner.close();
    }

    public void jugarTurno(int fila1, int col1, int fila2, int col2) {
        if (!tablero.validarSeleccion(fila1, col1) || !tablero.validarSeleccion(fila2, col2)) {
            System.out.println("Selección inválida. Intenta de nuevo.");
            return;
        }

        Ficha ficha1 = tablero.obtenerFicha(fila1, col1);
        Ficha ficha2 = tablero.obtenerFicha(fila2, col2);

        // Mostrar las fichas seleccionadas
        System.out.println("\nSeleccionaste:");
        System.out.println("Ficha 1: " + ficha1.getSimbolo() + " (posición: " + fila1 + "," + col1 + ")");
        System.out.println("Ficha 2: " + ficha2.getSimbolo() + " (posición: " + fila2 + "," + col2 + ")");
        
        ficha1.mostrar();
        ficha2.mostrar();
        
        // Mostrar el tablero con las fichas reveladas
        System.out.println("\nTablero actual:");
        tablero.mostrarTablero();

        if (ficha1.getSimbolo().equals(ficha2.getSimbolo())) {
            System.out.println("¡Emparejadas!");
            ficha1.emparejar();
            ficha2.emparejar();
            turnoActual.incrementarPuntaje();
        } else {
            System.out.println("No coinciden.");
            ficha1.ocultar();
            ficha2.ocultar();
            cambiarTurno();
        }

        if (tablero.todasEmparejadas()) {
            partidaActiva = false;
            mostrarResultado();
        }
    }

    private void cambiarTurno() {
        turnoActual = (turnoActual == jugador1) ? jugador2 : jugador1;
    }

    public void mostrarResultado() {
        System.out.println("\n=== JUEGO TERMINADO ===");
        System.out.println(jugador1.getNombre() + ": " + jugador1.getPuntaje() + " puntos.");
        System.out.println(jugador2.getNombre() + ": " + jugador2.getPuntaje() + " puntos.");
        if (jugador1.getPuntaje() > jugador2.getPuntaje()) {
            System.out.println("¡Ganador: " + jugador1.getNombre() + "!");
        } else if (jugador2.getPuntaje() > jugador1.getPuntaje()) {
            System.out.println("¡Ganador: " + jugador2.getNombre() + "!");
        } else {
            System.out.println("¡Es un empate!");
        }
    }
}