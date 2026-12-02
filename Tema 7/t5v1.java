import java.util.Arrays;
import java.util.Scanner;

public class t5v1 {
    /*
     * 13. Que lea 5 números por teclado, los copie
     * a otro array multiplicados por 2 y los
     * muestre todos ordenados usando un tercer array.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] v1 = new int[5];
        int[] v2 = new int[5];
        int[] v3 = new int[10];

        System.out.println("Introduzca 5 números");
        for (int i = 0; i < v1.length; i++) {
            v1[i] = input.nextInt();
        }

        for (int i = 0; i < v1.length; i++) {
            v2[i] = v1[i] * 2;
        }

        for (int i = 0; i < v1.length; i++) {
            v3[i] = v1[i];
            v3[i + 5] = v2[i];
        }

        Arrays.sort(v3);

        System.out.println("Los números ordenados son:");
        for (int i = 0; i < v3.length; i++) {
            System.out.println(v3[i]);
        }
        input.close();
    }
}