public class Matriz8 {
    /*
     * 8. Contar números pares e impares
     * Desarrolla un programa que genere una matriz de 5 × 5 con números aleatorios
     * entre 1 y 100.
     * A continuación, deberá mostrar:
     * La cantidad de números pares.
     * La cantidad de números impares.
     * El porcentaje de números pares respecto al total
     */

    public static int[][] matriz = new int[5][5];
    public static int pares = 0, impares = 0;

    public static void llenarMatriz() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = (int) (1 + Math.random() * 100);
                if (matriz[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }
    }

    public static void mostrarMatriz() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%3d ", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] arg) {

        llenarMatriz();
        System.out.println("La matriz es: ");
        System.out.println("====================");
        mostrarMatriz();
        System.out.println();

        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
        System.out.printf("Porcentaje de números pares: %.2f%%\n", (double) pares / 25 * 100);
    }
}