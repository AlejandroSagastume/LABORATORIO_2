import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del Jugador 1:");
        String nombreJugador1 = scanner.nextLine();

        System.out.println("Ingrese el nombre del Jugador 2:");
        String nombreJugador2 = scanner.nextLine();

        System.out.println("Seleccione el tamaño del tablero (4 para 4x4, 6 para 6x6):");
        int tamanoTablero = scanner.nextInt();

        Juego juego = new Juego(nombreJugador1, nombreJugador2, tamanoTablero);
        juego.iniciarPartida();
    }
}