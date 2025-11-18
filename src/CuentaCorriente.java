public class CuentaCorriente extends Cuenta{
    int sobregiro;

    public CuentaCorriente(int numeroCuenta, int saldo, String titular, int sobregiro) {
        super(numeroCuenta, saldo, titular);
        this.sobregiro = sobregiro;
    }
//pisa el metodo abstracto
    @Override
    public void MostrarInformacion() {
        System.out.println("--------------");
        System.out.println("Cuenta corriente:");
        System.out.println("NumeroCuenta: " + this.numeroCuenta);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Titular: " + this.titular);
        System.out.println("Sobregiro: " + this.sobregiro);
    }
}
