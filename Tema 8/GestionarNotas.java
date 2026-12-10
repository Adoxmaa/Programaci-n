import java.util.Scanner;
public class GestionarNotas {
// 11. Gestión de notas de alumnos
// Una academia necesita gestionar las notas de sus alumnos.
// Utiliza una matriz bidimensional en la que las filas 
// representen a los alumnos y las columnas a las asignaturas.
// El programa deberá:
// Solicitar las notas de 5 alumnos en 4 asignaturas.
// Calcular la media de cada alumno.
// Calcular la media de cada asignatura.
// Identificar al alumno con la mejor media.
// Mostrar las notas de todos los alumnos.
    public static void main(String[] arg) {
        Scanner input = new Scanner (System.in);
        int media=0, mediaTotal=0;
        String [][]busca= new String [5][4];
String[][] alumnos = {
    {"",        "Matemáticas", "Lengua", "Historia", "Inglés", "Física", "Química"},
    {"Carlos",  "8",           "7",      "9",        "6",      "8",      "7"},
    {"María",   "9",           "10",     "8",        "9",      "7",      "8"},
    {"Pedro",   "6",           "7",      "8",        "5",      "9",      "6"},
    {"Lucía",   "10",          "9",      "9",        "10",     "8",      "9"},
    {"Javier",  "7",           "6",      "5",        "8",      "9",      "7"},
    {"Ana",     "8",           "9",      "7",        "8",      "10",     "9"}
};
// Solicitar las notas de 5 alumnos en 4 asignaturas.

    System.out.println("Introduzca los nombres de los alumnos que deseé comprobar");
    for (int i =0; i<5; i++){
        busca[i][0]= input.nextLine();
    }
        System.out.println("Introduzca los nombres de las asignaturas que deseé comprobar");
    for (int i =0; i<4; i++){
        busca[0][i]= input.nextLine();
    }

    //Buscar posición alumnos y asignaturas
// Calcular la media de cada alumno.



    }
}