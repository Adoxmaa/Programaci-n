public class Matriz6 {
    // 6. Diagonal principal y secundaria
    // Crea un programa que solicite una matriz
    // cuadrada de 5 × 5. Deberá calcular y mostrar:
    // Los elementos de la diagonal principal.
    // Los elementos de la diagonal secundaria.
    // La suma de cada diagonal.

    public static int matriz[][] = {
            { 1, 2, 3, 4, 5 },
            { 6, 7, 8, 9, 10 },
            { 11, 12, 13, 14, 15 },
            { 16, 17, 18, 19, 20 },
            { 21, 22, 23, 24, 25 } };
    public static int sumaDiagonal1 = 0, sumaDiagonal2 = 0;

    public static void diagonalPrincipal() {
        System.out.println("Los elementos de la diagonal principal son: ");
        for (int i = 0, j = 0; i < 5; i++, j++) {
            System.out.print(matriz[i][j] + " ");
            sumaDiagonal1 += matriz[i][j];
        }
        System.out.println();
    }

    public static void diagonalSecundaria() {
        System.out.println("Los elementos de la diagonal secundaria son: ");
        for (int i = 0, j = 4; i < 5; i++, j--) {
            System.out.print(matriz[i][j] + " ");
            sumaDiagonal2 += matriz[i][j];
        }
        System.out.println();
    }

    public static void mostrarMatriz() {
        System.out.println("La matriz es: ");
        System.out.println("====================");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%3d ", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        mostrarMatriz();
        System.out.println();
        diagonalPrincipal();
        System.out.println();
        diagonalSecundaria();
        System.out.println();

        System.out.println("La suma de la diagonal principal es: " + sumaDiagonal1);
        System.out.println("La suma de la diagonal secundaria es: " + sumaDiagonal2);

    }
}