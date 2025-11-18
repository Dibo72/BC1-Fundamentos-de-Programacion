public class CuentaAhorros extends Cuenta {
    int intereses;

    public CuentaAhorros(int numeroCuenta, int saldo, String titular, int intereses) {
        super(numeroCuenta, saldo, titular);
        this.intereses = intereses;
    }
//pisa el metodo abstracto
    @Override
    public void MostrarInformacion() {
        System.out.println("-------------------");
        System.out.println("Cuenta de ahorros:");
        System.out.println("Numero de cuenta: "+ this.numeroCuenta);
        System.out.println("Saldo: "+ this.saldo);
        System.out.println("Titular: "+ this.titular);
        System.out.println("Intereses: "+ this.intereses + "%");
    }
}
