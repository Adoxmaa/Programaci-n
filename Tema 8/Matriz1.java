import java.util.Scanner;

public class Matriz1 {
    /*
     * 1. Desarrolla un programa que solicite al usuario las dimensiones
     * de una matriz bidimensional de números enteros. A continuación,
     * deberá pedir los valores de cada posición y mostrar la matriz
     * completa por pantalla.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int filas;
        int columnas;

        do {
            System.out.print("Introduzca el número de filas: ");
            filas = input.nextInt();
        } while (filas <= 0);

        do {
            System.out.print("Introduzca el número de columnas: ");
            columnas = input.nextInt();
        } while (columnas <= 0);

        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Posición [" + i + "][" + j + "]: ");
                matriz[i][j] = input.nextInt();
            }
        }

        System.out.println("La matriz es:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        input.close();
    }
}