package ec.edu.uce.miBanco;

public class ClienteTest {

    public static void main(String[] args) {
        crearClienteValido();
        validarIdNegativo();
        validarNombreConNumeros();
        validarEdadNegativa();

        System.out.println("ClienteTest ejecutado correctamente.");
    }

    static void crearClienteValido() {
        Cliente cliente = new Cliente(1, "Carlos", 19);

        if (cliente.getId() != 1) {
            throw new RuntimeException("Error: ID incorrecto.");
        }

        if (!cliente.getNombre().equals("Carlos")) {
            throw new RuntimeException("Error: nombre incorrecto.");
        }

        if (cliente.getEdad() != 19) {
            throw new RuntimeException("Error: edad incorrecta.");
        }
    }

    static void validarIdNegativo() {
        try {
            new Cliente(-1, "Carlos", 19);
            throw new RuntimeException("Error: debio validar ID negativo.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion correcta: ID negativo.");
        }
    }

    static void validarNombreConNumeros() {
        try {
            new Cliente(1, "Carlos123", 19);
            throw new RuntimeException("Error: debio validar nombre con numeros.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion correcta: nombre con numeros.");
        }
    }

    static void validarEdadNegativa() {
        try {
            new Cliente(1, "Carlos", -5);
            throw new RuntimeException("Error: debio validar edad negativa.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion correcta: edad negativa.");
        }
    }
}
