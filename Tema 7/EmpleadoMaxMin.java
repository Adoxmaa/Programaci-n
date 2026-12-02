public class EmpleadoMaxMin {
    /*
     * 22. Si disponemos de los 2 vectores del ejercicio anterior,
     * calcula y muestra por pantalla el empleado que más gana
     * y el que menos gana.
     */
    public static final int PRECIO_HORA = 20;

    public static void Empleados() {
        String[] nom = { "Alejandro", "María", "Daniel", "Laura", "Pablo", "Carmen", "Javier", "Lucía", "Antonio",
                "Elena", "David", "Sara", "Miguel", "Paula", "Carlos", "Andrea", "Francisco", "Marta", "Sergio",
                "Natalia", "Álvaro", "Isabel", "Raúl", "Cristina", "Manuel", "Claudia", "Roberto", "Beatriz",
                "Fernando", "Patricia" };
        int[] horas = { 168, 140, 192, 120, 220, 152, 100, 160, 240, 128, 180, 80, 208, 144, 260, 112, 200, 160, 60,
                172, 232, 136, 188, 88, 248, 148, 40, 180, 216, 72 };

        int posMax = 0;
        int posMin = 0;

        for (int i = 1; i < nom.length; i++) {
            if (horas[i] > horas[posMax]) {
                posMax = i;
            }
            if (horas[i] < horas[posMin]) {
                posMin = i;
            }
        }

        System.out.println("Empleado que más gana: " + nom[posMax] + " (" + horas[posMax] + " h) -> "
                + horas[posMax] * PRECIO_HORA + " €");
        System.out.println("Empleado que menos gana: " + nom[posMin] + " (" + horas[posMin] + " h) -> "
                + horas[posMin] * PRECIO_HORA + " €");
    }

    public static void main(String[] args) {
        Empleados();
    }
}