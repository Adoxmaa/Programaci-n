import java.util.Scanner;

public class Tienda {
    /*
     * 23. Que gestione los datos de stock de una
     * tienda de comestibles, la información a
     * recoger será: nombre del producto, precio,
     * cantidad en stock. La tienda dispone de
     * 10 productos distintos. El programa debe
     * ser capaz de: (Puedes utilizar 3 arrays,
     * para nombre, stock y precio).
     * a. Dar de alta un producto nuevo.
     * b. Buscar un producto por su nombre.
     * c. Modificar el stock y precio de un producto dado.
     */

    static final int MAX_PRODUCTOS = 10;
    static Scanner input = new Scanner(System.in);

    // Muestra el menú y devuelve la opción elegida
    public static int menu() {
        System.out.println("\nBienvenido al gestor de la tienda");
        System.out.println("==================================");
        System.out.println("1) Dar de alta un producto nuevo.");
        System.out.println("2) Buscar un producto por su nombre.");
        System.out.println("3) Modificar el stock y precio de un producto dado.");
        System.out.println("0) Abandonar el programa");
        int opcion = input.nextInt();
        input.nextLine(); // limpia el salto de línea
        return opcion;
    }

    // Devuelve la posición del producto o -1 si no existe
    public static int buscarProducto(String[] nombre, int total, String buscado) {
        for (int i = 0; i < total; i++) {
            if (buscado.equalsIgnoreCase(nombre[i])) {
                return i;
            }
        }
        return -1;
    }

    // Da de alta un producto y devuelve el nuevo total
    public static int alta(String[] nombre, double[] precio, int[] stock, int total) {
        if (total == MAX_PRODUCTOS) {
            System.out.println("La tienda ya tiene " + MAX_PRODUCTOS + " productos.");
            return total;
        }
        System.out.println("Introduzca el nombre del nuevo producto:");
        nombre[total] = input.nextLine();
        System.out.println("Introduzca el precio de dicho producto:");
        precio[total] = input.nextDouble();
        System.out.println("Introduzca el stock de dicho producto:");
        stock[total] = input.nextInt();
        input.nextLine();
        System.out.println("Producto dado de alta.");
        return total + 1;
    }

    // Busca un producto por nombre y muestra sus datos
    public static void buscar(String[] nombre, double[] precio, int[] stock, int total) {
        System.out.println("Introduzca el nombre del producto a buscar:");
        int j = buscarProducto(nombre, total, input.nextLine());
        if (j == -1) {
            System.out.println("Producto no encontrado.");
        } else {
            System.out.println("Se ha encontrado el producto " + nombre[j]);
            System.out.println("El precio es: " + precio[j]);
            System.out.println("El stock restante es de: " + stock[j]);
        }
    }

    // Modifica precio y stock de un producto existente
    public static void modificar(String[] nombre, double[] precio, int[] stock, int total) {
        System.out.println("Introduzca el nombre del producto a modificar:");
        int j = buscarProducto(nombre, total, input.nextLine());
        if (j == -1) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.println("Introduzca el nuevo precio del producto " + nombre[j] + ":");
        precio[j] = input.nextDouble();
        System.out.println("Introduzca el nuevo stock del producto " + nombre[j] + ":");
        stock[j] = input.nextInt();
        input.nextLine();
        System.out.println("Producto modificado.");
    }

    public static void main(String[] args) {
        String[] nombre = new String[MAX_PRODUCTOS];
        double[] precio = new double[MAX_PRODUCTOS];
        int[] stock = new int[MAX_PRODUCTOS];
        int total = 0;
        int opcion;

        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    total = alta(nombre, precio, stock, total);
                    break;
                case 2:
                    buscar(nombre, precio, stock, total);
                    break;
                case 3:
                    modificar(nombre, precio, stock, total);
                    break;
                case 0:
                    System.out.println("Ha salido del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        input.close();
    }
}
