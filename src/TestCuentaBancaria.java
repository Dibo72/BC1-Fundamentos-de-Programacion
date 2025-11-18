
public class TestCuentaBancaria {
    public static void main(String[] args) {
        Cuenta cuenta1 = new CuentaAhorros(1234, 1000, "Hugo", 5);
        Cuenta cuenta2 = new CuentaCorriente(2341, 0, "Unai", 30);
        //llama al metodod mostrar informacion
        cuenta1.MostrarInformacion();
        cuenta2.MostrarInformacion();
    }
}