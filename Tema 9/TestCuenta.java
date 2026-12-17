public class TestCuenta {
    public static void main(String[] arg) {
        Cuenta c1 = new Cuenta();
        Cuenta c2 = new Cuenta("Pepe", 100);
        System.out.println(
                "El titular de la cuenta c1 es " + c1.getTitular() + " el saldo es igual a " + c1.getCantidad());
        System.out.println(
                "El titular de la cuenta c2 es " + c2.getTitular() + " el saldo es igual a " + c2.getCantidad());
        // Cambiamos el titular de la cuenta c1 e ingresamos 200
        System.out.println();
        c1.setTitular("Francisco");
        c1.Ingreso(200);
        System.out.println(
                "El titular de la cuenta c1 es " + c1.getTitular() + " el saldo es igual a " + c1.getCantidad());
        
    }
}
