package ec.edu.uce.miBanco;

public class Main {

    public static void main(String[] args) {

        Banco banco = new Banco("Banco UCE");

        Cliente cliente1 = new Cliente(1, "Carlos", 19);
        Cliente cliente2 = new Cliente(2, "Maria", 21);

        banco.validarDuplicados(cliente1);
        banco.validarDuplicados(cliente2);

        CuentaAhorro cuentaAhorro = new CuentaAhorro(125.0, 10.0);
        CuentaCorriente cuentaCorriente = new CuentaCorriente(200.0, 100.0);
        TarjetaCredito tarjetaCredito = new TarjetaCredito(100.0, 1000.0);

        cuentaAhorro.deposito(50.0);
        cuentaAhorro.retiro(25.0);
        cuentaAhorro.calculoInteres();

        cuentaCorriente.deposito(100.0);
        cuentaCorriente.retiro(250.0);

        Empleado emp1 = new Empleado(
                100,
                "Pedro",
                "111-22-3333",
                700.0
        );

        Empleado emp2 = new Gerente(
                101,
                "Ana",
                "123-45-6789",
                850.0,
                "Administracion"
        );

        Empleado emp3 = new Gerente(
                102,
                "Luis",
                "999-88-7777",
                950.0,
                "Finanzas"
        );

        banco.validarDuplicados(emp1);
        banco.validarDuplicados(emp2);
        banco.validarDuplicados(emp3);

        System.out.println("Sistema bancario ejecutado correctamente.");
        System.out.println("Banco: " + banco.getNombre());
        System.out.println();

        System.out.println("===== CLIENTES =====");
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println();

        System.out.println("===== CUENTAS =====");
        System.out.println(cuentaAhorro);
        System.out.println(cuentaCorriente);
        System.out.println(tarjetaCredito);
        System.out.println();

        System.out.println("===== EMPLEADOS =====");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println();

        System.out.println("Saldo Cuenta Ahorro: " + cuentaAhorro.getBalance());
        System.out.println("Saldo Cuenta Corriente: " + cuentaCorriente.getBalance());
    }
}
