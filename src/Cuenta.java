public abstract class Cuenta {
    int numeroCuenta;
    int saldo;
    String titular;

    public Cuenta(int numeroCuenta, int saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }
//crea un metodo que tiene que ser pisado por las subclases
    public abstract void MostrarInformacion();
}
