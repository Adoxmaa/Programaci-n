import java.util.Scanner;

public class Aparcamiento {

  // Constante: valor fijo usado en varias partes (registrarEntrada y main)
  static final int NO_HAY_PLAZA = -1;

  static Scanner sc = new Scanner(System.in);

  // Pide un entero y repite la petición mientras se escriba otra cosa (letras, símbolos...)
  public static int leerEntero(String mensaje) {
    System.out.println(mensaje);
    while (!sc.hasNextInt()) {
      System.out.println("Error: debe introducir un número entero.");
      sc.next(); // descarta el texto incorrecto
      System.out.println(mensaje);
    }
    return sc.nextInt();
  }

  // Cuenta las plazas libres (false = libre, true = ocupada)
  public static int plazasLibres(boolean[] plazas) {
    int libres = 0;
    for (int i = 0; i < plazas.length; i++) {
      if (!plazas[i]) {
        libres++;
      }
    }
    return libres;
  }

  // Calcula el porcentaje de plazas ocupadas respecto al total
  public static double porcentajeOcupacion(boolean[] plazas) {
    int ocupadas = plazas.length - plazasLibres(plazas);
    return ocupadas * 100.0 / plazas.length;
  }

  // Ocupa la primera plaza libre. Devuelve su número (1..N) o NO_HAY_PLAZA si está lleno
  public static int registrarEntrada(boolean[] plazas) {
    for (int i = 0; i < plazas.length; i++) {
      if (!plazas[i]) {
        plazas[i] = true;
        return i + 1;
      }
    }
    return NO_HAY_PLAZA;
  }

  // Libera una plaza. Devuelve false si el número no es válido o ya estaba libre
  public static boolean registrarSalida(boolean[] plazas, int numPlaza) {
    if (numPlaza < 1 || numPlaza > plazas.length || !plazas[numPlaza - 1]) {
      return false;
    }
    plazas[numPlaza - 1] = false;
    return true;
  }

  // Muestra el estado de cada plaza
  public static void mostrarEstado(boolean[] plazas) {
    for (int i = 0; i < plazas.length; i++) {
      String estado = plazas[i] ? "OCUPADA" : "libre";
      System.out.println("Plaza " + (i + 1) + ": " + estado);
    }
  }

  // Muestra el menú y devuelve la opción elegida
  public static int menu() {
    System.out.println("\n--- APARCAMIENTO ---");
    System.out.println("1. Registrar entrada");
    System.out.println("2. Registrar salida");
    System.out.println("3. Consultar plazas libres");
    System.out.println("4. Porcentaje de ocupación");
    System.out.println("5. Ver estado de las plazas");
    System.out.println("0. Salir");
    return leerEntero("Elija una opción:");
  }

  public static void main(String[] args) {
    int total;
    do {
      total = leerEntero("Introduzca el número de plazas del aparcamiento:");
      if (total <= 0) {
        System.out.println("El número de plazas debe ser mayor que 0.");
      }
    } while (total <= 0);

    boolean[] plazas = new boolean[total];
    int opcion;

    do {
      opcion = menu();
      switch (opcion) {
        case 1:
          int plaza = registrarEntrada(plazas);
          if (plaza == NO_HAY_PLAZA) {
            System.out.println("El aparcamiento está completo.");
          } else {
            System.out.println("Vehículo aparcado en la plaza " + plaza);
          }
          break;
        case 2:
          int num = leerEntero("Introduzca el número de plaza (1-" + total + "):");
          if (registrarSalida(plazas, num)) {
            System.out.println("Plaza " + num + " liberada.");
          } else {
            System.out.println("Plaza no válida o ya estaba libre.");
          }
          break;
        case 3:
          System.out.println("Plazas libres: " + plazasLibres(plazas) + " de " + total);
          break;
        case 4:
          System.out.printf("Ocupación: %.2f%%%n", porcentajeOcupacion(plazas));
          break;
        case 5:
          mostrarEstado(plazas);
          break;
        case 0:
          System.out.println("Hasta luego.");
          break;
        default:
          System.out.println("Opción no válida.");
      }
    } while (opcion != 0);

    sc.close();
  }
}
