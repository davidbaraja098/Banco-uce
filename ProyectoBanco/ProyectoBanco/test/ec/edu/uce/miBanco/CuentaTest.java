package ec.edu.uce.miBanco;

public class CuentaTest {

    public static void main(String[] args) {

        validarConstructorCuentaAhorro();
        validarConstructorCuentaCorriente();

        validarDepositoCuentaAhorroValido();
        validarDepositoCuentaAhorroInvalido();

        validarRetiroCuentaAhorroValido();
        validarRetiroCuentaAhorroInvalido();

        validarDepositoCuentaCorrienteValido();
        validarDepositoCuentaCorrienteInvalido();

        validarRetiroCuentaCorrienteValido();
        validarRetiroCuentaCorrienteConSobregiro();
        validarRetiroCuentaCorrienteInvalido();

        System.out.println("TODAS LAS PRUEBAS DE CUENTA FUERON EXITOSAS");
    }

    static void validarConstructorCuentaAhorro() {
        CuentaAhorro cuenta = new CuentaAhorro(100, 10);

        if (cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: balance inicial de CuentaAhorro incorrecto.");
        }
    }

    static void validarConstructorCuentaCorriente() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        if (cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: balance inicial de CuentaCorriente incorrecto.");
        }
    }

    static void validarDepositoCuentaAhorroValido() {
        CuentaAhorro cuenta = new CuentaAhorro(100, 10);

        boolean resultado = cuenta.deposito(50);

        if (!resultado || cuenta.getBalance() != 150) {
            throw new RuntimeException("Error: deposito valido en CuentaAhorro incorrecto.");
        }
    }

    static void validarDepositoCuentaAhorroInvalido() {
        CuentaAhorro cuenta = new CuentaAhorro(100, 10);

        boolean resultado = cuenta.deposito(0);

        if (resultado || cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: CuentaAhorro acepto deposito menor a 1.");
        }
    }

    static void validarRetiroCuentaAhorroValido() {
        CuentaAhorro cuenta = new CuentaAhorro(100, 10);

        boolean resultado = cuenta.retiro(40);

        if (!resultado || cuenta.getBalance() != 60) {
            throw new RuntimeException("Error: retiro valido en CuentaAhorro incorrecto.");
        }
    }

    static void validarRetiroCuentaAhorroInvalido() {
        CuentaAhorro cuenta = new CuentaAhorro(100, 10);

        boolean resultado = cuenta.retiro(150);

        if (resultado || cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: CuentaAhorro retiro mas del balance.");
        }
    }

    static void validarDepositoCuentaCorrienteValido() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        boolean resultado = cuenta.deposito(80);

        if (!resultado || cuenta.getBalance() != 180) {
            throw new RuntimeException("Error: deposito valido en CuentaCorriente incorrecto.");
        }
    }

    static void validarDepositoCuentaCorrienteInvalido() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        boolean resultado = cuenta.deposito(0);

        if (resultado || cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: CuentaCorriente acepto deposito menor a 1.");
        }
    }

    static void validarRetiroCuentaCorrienteValido() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        boolean resultado = cuenta.retiro(70);

        if (!resultado || cuenta.getBalance() != 30) {
            throw new RuntimeException("Error: retiro valido en CuentaCorriente incorrecto.");
        }
    }

    static void validarRetiroCuentaCorrienteConSobregiro() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        boolean resultado = cuenta.retiro(120);

        if (!resultado || cuenta.getBalance() != -20) {
            throw new RuntimeException("Error: retiro con sobregiro en CuentaCorriente incorrecto.");
        }
    }

    static void validarRetiroCuentaCorrienteInvalido() {
        CuentaCorriente cuenta = new CuentaCorriente(100, 50);

        boolean resultado = cuenta.retiro(200);

        if (resultado || cuenta.getBalance() != 100) {
            throw new RuntimeException("Error: CuentaCorriente retiro mas del balance + sobregiro.");
        }
    }
}