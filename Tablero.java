import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Tablero {
    private Ficha[][] fichas;
    private int tamano;

    private static final List<String> EMOJI_POOL = Arrays.asList(
        "CASA", "LORO", "LUNA", "TEMA", "PESO", "PESA", "PALA", "PELO",
        "GATO", "RATA", "AZUL", "NADA", "TRES", "DADO", "FOCA", "DEDO",
        "ARPA", "ZAPO", "TELA", "VELA", "MONO", "LUPA", "PAPA", "PALO"
    );

    public Tablero(int tamano) {
        this.tamano = tamano;
        this.fichas = new Ficha[tamano][tamano];
    }

    public void inicializar() {
        ArrayList<String> simbolos = new ArrayList<>();
        int numPares = (tamano * tamano) / 2;

        if (numPares > EMOJI_POOL.size()) {
            System.err.println("Advertencia: No hay suficientes símbolos únicos. Se usarán genéricos.");
            for (int i = 0; i < numPares; i++) {
                simbolos.add("S" + i);
                simbolos.add("S" + i);
            }
        } else {
            List<String> simbolosDisponibles = new ArrayList<>(EMOJI_POOL);
            Collections.shuffle(simbolosDisponibles);

            List<String> simbolosParaJuego = simbolosDisponibles.subList(0, numPares);

            simbolos.addAll(simbolosParaJuego);
            simbolos.addAll(simbolosParaJuego);
        }

        Collections.shuffle(simbolos);

        int index = 0;
        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                fichas[i][j] = new Ficha(simbolos.get(index++));
            }
        }
    }

    public void mostrarTablero() {
        System.out.print("   ");
        for (int j = 0; j < tamano; j++) {
            System.out.print(" " + j + "   ");
        }
        System.out.println();
        
        for (int i = 0; i < tamano; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < tamano; j++) {
                if (fichas[i][j].isVisible() || fichas[i][j].isEmparejada()) {
                    System.out.print("[" + fichas[i][j].getSimbolo() + "] ");
                } else {
                    System.out.print("[ ? ] ");
                }
            }
            System.out.println();
        }
    }

    public boolean validarSeleccion(int fila, int columna) {
        return fila >= 0 && fila < tamano && columna >= 0 && columna < tamano &&
               !fichas[fila][columna].isVisible() && !fichas[fila][columna].isEmparejada();
    }

    public Ficha obtenerFicha(int fila, int columna) {
        return fichas[fila][columna];
    }

    public boolean todasEmparejadas() {
        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                if (!fichas[i][j].isEmparejada()) {
                    return false;
                }
            }
        }
        return true;
    }
}