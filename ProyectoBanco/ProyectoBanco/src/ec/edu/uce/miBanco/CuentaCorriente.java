package ec.edu.uce.miBanco;

/**
 * Cuenta corriente que permite retirar usando el saldo mas el sobregiro disponible.
 */
public class CuentaCorriente extends Cuenta {
    private double sobregiro;

    public CuentaCorriente(double balance, double sobregiro) {
        super(balance);
        setSobregiro(sobregiro);
    }

    public CuentaCorriente(double balance) {
        this(balance, 0.0);
    }

    public CuentaCorriente(String numeroCuenta, double balance, double sobregiro) {
        this(balance, sobregiro);
    }

    public double getSobregiro() {
        return sobregiro;
    }

    public double getLimiteSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        if (sobregiro < 0) {
            throw new IllegalArgumentException("El sobregiro no puede ser negativo.");
        }
        this.sobregiro = sobregiro;
    }

    public void setLimiteSobregiro(double sobregiro) {
        setSobregiro(sobregiro);
    }

    @Override
    public boolean deposito(double monto) {
        if (monto <= 1) {
            return false;
        }
        if (balance < 0) {
            double deuda = Math.abs(balance);
            if (monto >= deuda) {
                balance = monto - deuda;
            } else {
                balance += monto;
            }
        } else {
            balance += monto;
        }
        return true;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto <= 0 || monto > balance + sobregiro) {
            return false;
        }
        balance -= monto;
        return true;
    }

    @Override
    public String toString() {
        return String.format(
                "Cuenta Corriente: [saldo actual : %.2f] [sobregiro: %.2f]",
                getBalance(),
                sobregiro
        );
    }
}
