import java.util.Scanner;

public class TresEnRaya {
    // 10. Juego de tres en raya
    // Desarrolla una versión del juego tres
    // en raya para dos jugadores utilizando
    // una matriz de caracteres de 3 × 3.
    // El programa deberá:
    // Mostrar el tablero después de cada movimiento.
    // Permitir alternar los turnos entre los jugadores X y O.
    // Comprobar si algún jugador ha conseguido tres símbolos en línea.
    // Detectar cuándo se produce un empate.

    public static char[][] tablero = new char[3][3];
    public static int fila = 0, columna = 0, jugador = (int) ((Math.random() * 2) + 1), fin = 0;
    public static boolean juegoEmpate = false, juegoTerminado = false;
    public static Scanner input = new Scanner(System.in);

    public static void mostrarTablero() {
        System.out.println("Tablero actual:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void colocarFicha() {
        fin = 0;
        if (tablero[fila - 1][columna - 1] == ' ') {
            if (jugador == 1) {
                tablero[fila - 1][columna - 1] = 'X';
                jugador = 2;
                fin = 1;
            } else {
                tablero[fila - 1][columna - 1] = 'O';
                jugador = 1;
                fin = 1;
            }
        } else {
            System.out.println("Esta posición ya está ocupada, introduzca otra fila y columna");
            fila = input.nextInt();
            columna = input.nextInt();
        }
    }

    public static void comprobarGanador(int fila, int columna, int jugador) {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == 'X' && tablero[i][1] == 'X' && tablero[i][2] == 'X') {
                System.out.println("El jugador 1 ha ganado");
                juegoTerminado = true;
                break;
            } else if (tablero[i][0] == 'O' && tablero[i][1] == 'O' && tablero[i][2] == 'O') {
                System.out.println("El jugador 2 ha ganado");
                juegoTerminado = true;
                break;
            } else {
                continue;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (tablero[0][i] == 'X' && tablero[1][i] == 'X' && tablero[2][i] == 'X') {
                System.out.println("El jugador 1 ha ganado");
                juegoTerminado = true;
                break;
            } else if (tablero[0][i] == 'O' && tablero[1][i] == 'O' && tablero[2][i] == 'O') {
                System.out.println("El jugador 2 ha ganado");
                juegoTerminado = true;
                break;
            } else {
                continue;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (tablero[0][0] == 'X' && tablero[1][1] == 'X' && tablero[2][2] == 'X') {
                System.out.println("El jugador 1 ha ganado");
                juegoTerminado = true;
                break;
            } else if (tablero[0][0] == 'O' && tablero[1][1] == 'O' && tablero[2][2] == 'O') {
                System.out.println("El jugador 2 ha ganado");
                juegoTerminado = true;
                break;
            } else {
                continue;
            }
        }

    }

    public static void comprobarEmpate() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') {
                    juegoEmpate = false;
                    break;
                } else {
                    juegoEmpate = true;
                }
            }
        }
    }

    public static void main(String[] arg) {

        // inicializar tablero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }

        System.out.println("Bienvenido al juego de Tres en Raya");
        System.out.println("Jugador 1: X");
        System.out.println("Jugador 2: O");
        do {

            if (jugador == 1) {
                System.out.println("Turno del jugador 1 (X)");
            } else {
                System.out.println("Turno del jugador 2 (O)");
            }
            mostrarTablero();
            do {

                System.out.println("Introduzca la fila y la columna donde quiere colocar su ficha");
                fila = input.nextInt();
                columna = input.nextInt();
            } while (fila < 1 || fila > 3 || columna < 1 || columna > 3);

            // colocar ficha e invalidar
            do {
                colocarFicha();
            } while (fin != 1);

            comprobarGanador(fila, columna,  jugador);

            comprobarEmpate();

        } while (juegoTerminado == false || juegoEmpate == false);
        mostrarTablero();
        System.out.println("Juego terminado");

    }
}
