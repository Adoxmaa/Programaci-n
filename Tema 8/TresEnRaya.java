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

    public static         char[][] tablero = new char[3][3];
       public static int fila = 0, columna = 0, jugador = (int) ((Math.random() * 2) + 1),fin=0;
       public static boolean juegoEmpate = false, juegoTerminado = false;
public static         Scanner input = new Scanner(System.in);


    public static void iniciarTablero (){
                for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
    }
    
    
    
       public static void turnoJugador (){
         System.out.println("El jugador " + jugador + " comienza");
        System.out.println("Introduzca la fila y la columna donde quiere colocar su ficha");
        fila = input.nextInt();
        columna = input.nextInt();
    }
public static char colocarFicha (){
    do {
                if (tablero[fila - 1][columna - 1] == ' ') {
                    if (jugador == 1) {
                        tablero[fila - 1][columna - 1] = 'X';
                        jugador = 2;
                        fin =1;
                    } else {
                        tablero[fila - 1][columna - 1] = 'O';
                        jugador = 1;
                        fin =1;
                    }
                } else {
                    System.out.println("Esta posición ya está ocupada, introduzca otra fila y columna");
                    fila = input.nextInt();
                    columna = input.nextInt();
                }
    }while (fin!=1);
    return tablero[][];
}
    public static void main(String[] arg) {
        
iniciarTablero ();
        System.out.println("Bienvenido al juego de Tres en Raya");
        System.out.println("Jugador 1: X");
        System.out.println("Jugador 2: O");
        turnoJugador ();

        do { 

        // colocar ficha e invalidar

    
        // mostrar tablero
        System.out.println("Tablero actual:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
        // Comprobar si algún jugador ha conseguido tres símbolos en línea.

        // Comprobar filas
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(tablero[i][j] == 'X' && tablero[i][j+1] == 'X' && tablero[i][j+2] == 'X'){
                    System.out.println("El jugador 1 ha ganado");
                    juegoTerminado = true;
                }
            else if (tablero[i][j] == 'O' && tablero[i][j+1] == 'O' && tablero[i][j+2] == 'O'){
                    System.out.println("El jugador 2 ha ganado");
                    juegoTerminado = true;
                }
            }

        }

        // comprobar columnas
for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(tablero[j][i] == 'X' && tablero[j+1][i] == 'X' && tablero[j+2][i] == 'X'){
                    System.out.println("El jugador 1 ha ganado");
                    juegoTerminado = true;
                }
            else if (tablero[j][i] == 'O' && tablero[j+1][i] == 'O' && tablero[j+2][i] == 'O'){
                    System.out.println("El jugador 2 ha ganado");
                    juegoTerminado = true;
                }
            }

        }

// comprobar diagonnales
for (int i = 0, j = 0; i < 3; i++, j++) {
                if(tablero[i][j] == 'X' && tablero[i][j+1] == 'X' && tablero[i][j+2] == 'X'){
                    System.out.println("El jugador 1 ha ganado");
                    juegoTerminado = true;
                }
            else if (tablero[i][j] == 'O' && tablero[i][j+1] == 'O' && tablero[i][j+2] == 'O'){
                    System.out.println("El jugador 2 ha ganado");
                    juegoTerminado = true;
                }
        }

    // Detectar cuándo se produce un empate.

    for (int i = 0; i<3 ; i++){
        for (int j=0; j<3 ; j++){
            if (tablero [i][j] == ' '){
                juegoEmpate = false;
                break;
            } else {
                juegoEmpate = true;
            }
        }
    }

}while(juegoTerminado!= true || juegoEmpate != true);
System.out.println("Juego terminado");

    }
}
