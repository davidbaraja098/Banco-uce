package ec.edu.uce.miBanco;

/**
 * Cuenta de ahorro que permite depositos, retiros sin sobregiro y calculo de interes.
 */
public class CuentaAhorro extends Cuenta {
    public static final double TASA_INTERES = 0.10;
    private double montoInteres;

    public CuentaAhorro(double balance, double montoInteres) {
        super(balance);
        setMontoInteres(montoInteres);
    }

    public CuentaAhorro(double balance) {
        this(balance, 0.0);
    }

    public CuentaAhorro(String numeroCuenta, double balance, double montoInteres) {
        this(balance, montoInteres);
    }

    public double getMontoInteres() {
        return montoInteres;
    }

    public void setMontoInteres(double montoInteres) {
        if (montoInteres < 0) {
            throw new IllegalArgumentException("El monto de interes no puede ser negativo.");
        }
        this.montoInteres = montoInteres;
    }

    @Override
    public boolean deposito(double monto) {
        if (monto < 1) {
            return false;
        }
        balance += monto;
        return true;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto <= 0 || monto > balance) {
            return false;
        }
        balance -= monto;
        return true;
    }

    public double calculoInteres() {
        double interesCalculado = balance * TASA_INTERES;
        montoInteres += interesCalculado;
        balance += interesCalculado;
        return montoInteres;
    }

    public void aplicarInteres() {
        calculoInteres();
    }

    @Override
    public String toString() {
        return String.format(
                "Cuenta de Ahorro: [saldo actual : %.2f] [interes: %.2f]",
                getBalance(),
                montoInteres
        );
    }
}
