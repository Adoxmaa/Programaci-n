import java.util.Scanner;

public class Matriz3 {
    /*
     * 3. Diseña un programa que solicite los valores de una matriz
     * de 3 x 4. Una vez completada, deberá mostrar:
     * - El número mayor.
     * - El número menor.
     * - La posición (fila y columna) en la que se encuentran.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] matriz = new int[3][4];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Posición [" + i + "][" + j + "]: ");
                matriz[i][j] = input.nextInt();
            }
        }

        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        int filaMayor = 0, colMayor = 0;
        int filaMenor = 0, colMenor = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                    filaMayor = i;
                    colMayor = j;
                }
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    filaMenor = i;
                    colMenor = j;
                }
            }
        }

        System.out.println("La matriz es:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Número mayor: " + mayor + " (fila " + filaMayor + ", columna " + colMayor + ")");
        System.out.println("Número menor: " + menor + " (fila " + filaMenor + ", columna " + colMenor + ")");
        input.close();
    }
}