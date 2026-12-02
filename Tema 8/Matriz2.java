import java.util.Scanner;

public class Matriz2 {
    /*
     * 2. Crea un programa que genere una matriz de 4 x 5 con números
     * enteros introducidos por el usuario. El programa deberá calcular
     * y mostrar la suma de todos sus elementos.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] matriz = new int[4][5];
        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Posición [" + i + "][" + j + "]: ");
                matriz[i][j] = input.nextInt();
                suma += matriz[i][j];
            }
        }

        System.out.println("La matriz es:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("La suma de todos los elementos es: " + suma);
        input.close();
    }
}