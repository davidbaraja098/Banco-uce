package ec.edu.uce.miBanco;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa la entidad bancaria principal que administra clientes y empleados.
 */
public class Banco {
    private String nombre;
    private List<Cliente> clientes;
    private List<Empleado> empleados;

    public Banco(String nombre) {
        setNombre(nombre);
        this.clientes = new ArrayList<>();
        this.empleados = new ArrayList<>();
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre del banco no puede estar vacio.");
        this.nombre = nombre.trim();
    }

    public List<Cliente> getClientes() { return clientes; }
    public List<Empleado> getEmpleados() { return empleados; }

    public boolean agregarCliente(Cliente cliente) {
        if (cliente == null || validarDuplicados(cliente)) return false;
        return clientes.add(cliente);
    }

    public boolean agregarEmpleado(Empleado empleado) {
        if (empleado == null || validarDuplicados(empleado)) return false;
        return empleados.add(empleado);
    }

    public boolean validarDuplicados(Cliente cliente) {
        return clientes.contains(cliente);
    }

    public boolean validarDuplicados(Empleado empleado) {
        return empleados.contains(empleado);
    }
}
