public class Matriz4 {
    /*
     * 4. Suma de filas y columnas
     * Crea un programa que trabaje con una matriz de 4 × 4. Deberá calcular y
     * mostrar:
     * La suma de cada fila.
     * La suma de cada columna.
     * La suma total de todos los elementos.
     */
    public static void main(String[] arg) {
        int[][] matriz = { { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 } };

        int sumaFila = 0, sumaColumna = 0, sumaTotal = 0;

        for (int i = 0; i < 4; i++) {
            sumaFila = 0;
            sumaColumna = 0;
            for (int j = 0; j < 4; j++) {
                sumaFila += matriz[i][j];
                sumaColumna += matriz[j][i];
                sumaTotal += matriz[i][j];

            }
            System.out.println("La suma de la fila " + (i + 1) + " es de : " + sumaFila);
            System.out.println("La suma de la columna " + (i + 1) + " es de : " + sumaColumna);

        }
        System.out.println("La suma total de todos los elementos es de : " + sumaTotal);

    }
}