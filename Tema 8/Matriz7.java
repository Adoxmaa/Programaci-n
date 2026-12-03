import java.util.Scanner;

public class Matriz7 {
    // 7. Comprobar si una matriz es simétrica
    // Diseña un programa que solicite una matriz
    // cuadrada de dimensiones 4 × 4
    // y determine si es simétrica.
    // Una matriz es simétrica cuando los
    // elementos situados en posiciones
    // opuestas respecto a la
    // diagonal principal son iguales.
    public static int matriz[][] = new int[4][4];

    public static void llenarMatriz() {
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese los elementos de la matriz 4x4: ");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] = input.nextInt();
            }
        }
    }

    public static boolean esSimetrica() {
        boolean esSimetrica = false;
        for (int i = 0, k = 4; i < 4; i++, k--) {
            for (int j = 0, l = 4; j < 4; j++, l--) {
                if (matriz[i][j] == matriz[k][l]) {
                    esSimetrica = true;
                }
            }
        }
        return esSimetrica;
    }

    public static void main(String[] arg) {
        llenarMatriz();
        esSimetrica();

        if (esSimetrica() == true)
            System.out.println("La matriz es simétrica");
        else
            System.out.println("La matriz no es simétrica");

    }
}