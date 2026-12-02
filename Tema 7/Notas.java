import java.util.Scanner;

public class Notas {
    /*
     * 24. Que gestione las notas de una clase de 20 alumnos
     * de los cuales sabemos el nombre y la nota. El programa debe ser capaz de:
     * a. Buscar un alumno.
     * b. Modificar su nota.
     * c. Realizar la media de todas las notas.
     * d. Realizar la media de las notas menores de 5.
     * e. Mostrar el alumno que mejores notas ha sacado.
     * f. Mostrar el alumno que peores notas ha sacado.
     */
    static Scanner sc = new Scanner(System.in);

    static String[] nom = { "Alejandro", "María", "Daniel", "Laura", "Pablo", "Carmen", "Javier", "Lucía",
            "Antonio", "Elena", "David", "Sara", "Miguel", "Paula", "Carlos", "Andrea", "Francisco", "Marta",
            "Sergio", "Natalia" };
    static double[] nota = { 7.5, 4.0, 9.0, 3.5, 6.0, 8.25, 5.0, 2.5, 6.75, 9.5, 4.5, 7.0, 5.5, 3.0, 8.0, 6.5,
            4.75, 10.0, 1.5, 7.25 };

    public static int buscar(String nombre) {
        for (int i = 0; i < nom.length; i++) {
            if (nom[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public static void buscarAlumno() {
        System.out.print("Nombre del alumno: ");
        String nombre = sc.nextLine();
        int pos = buscar(nombre);
        if (pos == -1) {
            System.out.println("No existe ningún alumno con ese nombre.");
        } else {
            System.out.println(nom[pos] + " tiene un " + nota[pos]);
        }
    }

    public static void modificarNota() {
        System.out.print("Nombre del alumno: ");
        String nombre = sc.nextLine();
        int pos = buscar(nombre);
        if (pos == -1) {
            System.out.println("No existe ningún alumno con ese nombre.");
            return;
        }
        System.out.println("Nota actual de " + nom[pos] + ": " + nota[pos]);
        double nueva;
        do {
            System.out.print("Nueva nota (0-10): ");
            nueva = Double.parseDouble(sc.nextLine().replace(',', '.'));
        } while (nueva < 0 || nueva > 10);
        nota[pos] = nueva;
        System.out.println("Nota modificada.");
    }

    public static void mediaTotal() {
        double suma = 0;
        for (int i = 0; i < nota.length; i++) {
            suma += nota[i];
        }
        System.out.printf("Media de todas las notas: %.2f%n", suma / nota.length);
    }

    public static void mediaSuspensos() {
        double suma = 0;
        int cont = 0;
        for (int i = 0; i < nota.length; i++) {
            if (nota[i] < 5) {
                suma += nota[i];
                cont++;
            }
        }
        if (cont == 0) {
            System.out.println("No hay ninguna nota menor de 5.");
        } else {
            System.out.printf("Media de las notas menores de 5 (%d alumnos): %.2f%n", cont, suma / cont);
        }
    }

    public static void mejorAlumno() {
        int pos = 0;
        for (int i = 1; i < nota.length; i++) {
            if (nota[i] > nota[pos]) {
                pos = i;
            }
        }
        System.out.println("Mejor nota: " + nom[pos] + " con un " + nota[pos]);
    }

    public static void peorAlumno() {
        int pos = 0;
        for (int i = 1; i < nota.length; i++) {
            if (nota[i] < nota[pos]) {
                pos = i;
            }
        }
        System.out.println("Peor nota: " + nom[pos] + " con un " + nota[pos]);
    }

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("====================================");
            System.out.println("1. Buscar un alumno");
            System.out.println("2. Modificar su nota");
            System.out.println("3. Media de todas las notas");
            System.out.println("4. Media de las notas menores de 5");
            System.out.println("5. Alumno con la mejor nota");
            System.out.println("6. Alumno con la peor nota");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(sc.nextLine());
            System.out.println("====================================");

            switch (opcion) {
                case 1:
                    buscarAlumno();
                    break;
                case 2:
                    modificarNota();
                    break;
                case 3:
                    mediaTotal();
                    break;
                case 4:
                    mediaSuspensos();
                    break;
                case 5:
                    mejorAlumno();
                    break;
                case 6:
                    peorAlumno();
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}