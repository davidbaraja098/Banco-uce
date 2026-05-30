package ec.edu.uce.miBanco;

/**
 * Tarjeta de credito solicitada en la orden para presentar saldo y cupo.
 */
public class TarjetaCredito extends Cuenta {
    private double cupo;

    public TarjetaCredito(double balance, double cupo) {
        super(balance);
        setCupo(cupo);
    }

    public TarjetaCredito(double balance) {
        this(balance, 0.0);
    }

    public double getCupo() {
        return cupo;
    }

    public void setCupo(double cupo) {
        if (cupo < 0) {
            throw new IllegalArgumentException("El cupo no puede ser negativo.");
        }
        this.cupo = cupo;
    }

    @Override
    public boolean deposito(double monto) {
        if (monto <= 1) {
            return false;
        }
        balance += monto;
        return true;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto <= 0 || monto > balance + cupo) {
            return false;
        }
        balance -= monto;
        return true;
    }

    @Override
    public String toString() {
        return String.format("TarjetaCredito : [saldo actual : %.2f] [cupo: %.2f]", balance, cupo);
    }
}
