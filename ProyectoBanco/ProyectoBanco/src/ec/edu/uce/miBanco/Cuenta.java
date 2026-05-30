package ec.edu.uce.miBanco;

/**
 * Clase base abstracta para las cuentas del banco.
 */
public abstract class Cuenta {
    protected double balance;

    public Cuenta(double inicioBalance) {
        setBalance(inicioBalance);
    }

    public double getBalance() {
        return balance;
    }

    public double getSaldo() {
        return balance;
    }

    protected void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("El balance inicial no puede ser negativo.");
        }
        this.balance = balance;
    }

    protected void actualizarBalance(double balance) {
        this.balance = balance;
    }

    public abstract boolean deposito(double monto);

    public abstract boolean retiro(double monto);

    public void depositar(double monto) {
        if (!deposito(monto)) {
            throw new IllegalArgumentException("Deposito no permitido.");
        }
    }

    public void retirar(double monto) {
        if (!retiro(monto)) {
            throw new IllegalArgumentException("Retiro no permitido.");
        }
    }
}
