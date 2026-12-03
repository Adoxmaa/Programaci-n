public class Matriz9 {
    /*
     * 9. Multiplicación de dos matrices
     * Crea un programa que permita introducir
     * dos matrices de dimensiones 3 × 3 y
     * calcule su producto matricial.
     * El programa deberá mostrar las dos
     * matrices originales y la matriz resultante.
     */

    public static int[][] matriz1 = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 } };
    public static int[][] matriz2 = {
            { 9, 8, 7 },
            { 6, 5, 4 },
            { 3, 2, 1 } };
    public static int[][] matrizResultado = new int[3][3];


    public static int[][] multiplicarMatrices() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrizResultado[i][j] += matriz1[i][j] * matriz2[i][j];
            }
        }
        return matrizResultado;
    }


    public static void main(String[] arg) {
multiplicarMatrices();

        // mostrar matriz 1
        System.out.println("Matriz 1: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%2d ", matriz1[i][j]);
            }
            System.out.println();
        }
        // mostrar matriz 2
        System.out.println("Matriz 2: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%2d ", matriz2[i][j]);
            }
            System.out.println();
        }
        // mostrar matriz resultado
        System.out.println("Matriz resultado: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%2d ", matrizResultado[i][j]);
            }
            System.out.println();
        }

    }
}