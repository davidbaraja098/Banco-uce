package ec.edu.uce.miBanco;

public class Gerente extends Empleado {
    private String departamento;

    public Gerente() {
        super();
        this.departamento = "Sin departamento";
    }

    public Gerente(String departamento) {
        super();
        this.departamento = departamento;
    }

    public Gerente(int emId, String nombre, String ssn, double salary, String departamento) {
        super(emId, nombre, ssn, salary);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return super.toString() + " Gerente [Departamento=" + departamento + "]";
    }
}
