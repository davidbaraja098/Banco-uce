package ec.edu.uce.miBanco;

import java.util.Objects;

/**
 * Representa a un empleado del banco.
 */
public class Empleado {
    private int emId;
    private String nombre;
    private String ssn;
    private double salary;

    public Empleado() {
        this(1, "Sin nombre", "Sin SSN", 0.0);
    }

    public Empleado(int emId, String nombre, String ssn, double salary) {
        setEmId(emId);
        setNombre(nombre);
        setSsn(ssn);
        setSalary(salary);
    }

    public int getEmId() { return emId; }
    public void setEmId(int emId) {
        if (emId <= 0) throw new IllegalArgumentException("El ID del empleado debe ser mayor que cero.");
        this.emId = emId;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacio.");
        this.nombre = nombre.trim();
    }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) {
        if (ssn == null || ssn.trim().isEmpty()) throw new IllegalArgumentException("El SSN no puede estar vacio.");
        this.ssn = ssn.trim();
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary < 0) throw new IllegalArgumentException("El salario no puede ser negativo.");
        this.salary = salary;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Empleado)) return false;
        Empleado empleado = (Empleado) obj;
        return emId == empleado.emId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(emId);
    }

    @Override
    public String toString() {
        return "Empleado [ID=" + emId + ", Nombre=" + nombre + ", SSN=" + ssn + ", Salario=" + salary + "]";
    }
}
