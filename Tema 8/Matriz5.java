public class Matriz5 {
/*
5. Matriz transpuesta
Desarrolla un programa que solicite
una matriz de dimensiones 3 × 4 y genere
su matriz transpuesta. Recuerda que la
matriz transpuesta intercambia las
filas por las columnas.
*/
public static int [][] Intercambio () {
             int [][] matriz = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}};

         int [][] matrizTranspuesta = new int [4][3];

         for (int i =0; i<3; i++){
            for(int j=0; j<4;j++){
                matrizTranspuesta[j][i] = matriz[i][j];
            }
         }
         return matrizTranspuesta;
}
    public static void main (String [] arg){

            for (int i =0; i<4; i++){
            for(int j=0; j<3;j++){
                System.out.printf("%3d ", Intercambio ()[i][j]);
            }
            System.out.println();
         }
    }
}



