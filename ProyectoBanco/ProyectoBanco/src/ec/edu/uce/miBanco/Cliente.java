package ec.edu.uce.miBanco;

import java.util.Objects;

/**
 * Representa a un cliente del banco con su informacion personal basica.
 */
public class Cliente {
    private int id;
    private String nombre;
    private int edad;

    public Cliente() {
        this(1, "Sin Nombre", 0);
    }

    public Cliente(int id, String nombre, int edad) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
    }

    public int getId() { return id; }

    public void setId(int id) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        this.id = id;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacio.");
        if (!nombre.trim().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) throw new IllegalArgumentException("El nombre solo debe contener letras y espacios.");
        this.nombre = nombre.trim();
    }

    public int getEdad() { return edad; }

    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa.");
        this.edad = edad;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Cliente)) return false;
        Cliente cliente = (Cliente) obj;
        return id == cliente.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Cliente [ID=" + id + ", Nombre=" + nombre + ", Edad=" + edad + "]";
    }
}
