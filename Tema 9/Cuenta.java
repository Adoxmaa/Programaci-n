public class Cuenta {

    // 1) Crea una clase llamada Cuenta
    // que tendrá los siguientes atributos:
    // titular y cantidad (puede tener decimales).
    // El titular será obligatorio
    // y la cantidad es opcional.
    // Crea dos constructores que cumplan lo anterior.
    // Crea sus métodos get, set.
    // Tendrá dos métodos especiales:
    // ingresar(double cantidad):
    // se ingresa una cantidad a la cuenta,
    // si la cantidad introducida es negativa,
    // no se hará nada.
    // retirar(double cantidad):
    // se retira una cantidad a la cuenta,
    // si restando la cantidad actual a la que nos pasan es negativa,
    // la cantidad de la cuenta pasa a ser 0.
    String titular;
    double cantidad;

    // Constructor por defecto
    Cuenta() {
        titular = "Jonh";
        cantidad = 0;
    }

    // Constructor con parametros
    Cuenta(String newtitular, double newcantidad) {
        titular = newtitular;
        cantidad = newcantidad;
    }

    // Metodos setTitular
    void setTitular(String newtitular) {
        titular = newtitular;
    }

    // Metodo setCantidad
    void setCantidad(double newcantidad) {
        cantidad = newcantidad;
    }

    // Metodo getTitular
    String getTitular() {
        return titular;
    }

    // Metodo getCantidad
    double getCantidad() {
        return cantidad;
    }

    // Metodo ingresar
    double Ingreso(double newingreso) {
        cantidad += newingreso;
        return cantidad;
    }

    double Retirar(double newretiro) {
        cantidad -= newretiro;
        if (cantidad < 0)
            cantidad = 0;
        return cantidad;
    }
}