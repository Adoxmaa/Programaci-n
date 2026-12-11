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
        Scanner input = new Scanner(System.in);
        int media = 0, mediaTotal = 0;
        String asig= "";
        int[] materia = new int[4];
        int [] alum = new int[5];
        String[] notas = new String[20];

        String[][] alumnos = {
                { "", "matematicas", "lengua", "historia", "ingles", "fisica", "quimica" },
                { "Carlos", "8",       "7",      "9",        "6",      "8",      "7" },
                { "Carolina", "9",        "10",     "8",        "9",      "7",      "8" },
                { "Pedro", "6",         "7",     "8",        "5",     "9",       "6" },
                { "Alexandra", "10",        "9",     "9",       "10",     "8",       "9" },
                { "Javier", "7",        "6",     "5",        "8",     "9",       "7" },
                { "Ana", "8",           "9",     "7",        "8",    "10",       "9" }
        };

        System.out.println("Introduzca el nombre de las asignaturas a comprobar");
        for (int i =0; i<4; i++){
            asig= input.nextLine();
            for ( int j=0; j<7;j++){
            if (asig.equalsIgnoreCase(alumnos[0][j])){
                materia[i] = j;
            }}
        }
               
        System.out.println("Introduzca el nombre de los alumnos a comprobar");
        for (int i =0; i<5; i++){
            asig= input.nextLine();

            for ( int j=0; j<7;j++){
            if (asig.equalsIgnoreCase(alumnos[j][0])){
                alum[i] = j;
            }}
        }

        for (int i=0; i<5; i++){
            for (int j=0, k=0; j<4; j++, k++){
            notas[k] = alumnos[alum[i]][materia[j]];
            }
        }


                for (int i=0; i<5; i++){
            System.out.println(notas[i]);
            }
        
    // Calcular la media de cada alumno.



    }
}