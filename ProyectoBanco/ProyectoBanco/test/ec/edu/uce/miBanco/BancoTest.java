package ec.edu.uce.miBanco;

public class BancoTest {
    public static void main(String[] args) {
        crearBancoConNombreValido();
        crearBancoConNombreVacio();
        validarDuplicadoCliente();
        validarDuplicadoEmpleado();
        System.out.println("BancoTest ejecutado correctamente.");
    }

    static void crearBancoConNombreValido() {
        Banco banco = new Banco("Banco Nacional");
        if (!banco.getNombre().equals("Banco Nacional")) {
            throw new RuntimeException("Error: el nombre del banco no coincide.");
        }
    }

    static void crearBancoConNombreVacio() {
        try {
            new Banco("");
            throw new RuntimeException("Error: debio validar nombre vacio.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validacion correcta: banco sin nombre.");
        }
    }

    static void validarDuplicadoCliente() {
        Banco banco = new Banco("Banco Nacional");
        Cliente cliente1 = new Cliente(1, "Carlos", 19);
        Cliente cliente2 = new Cliente(1, "Carlos", 19);
        banco.agregarCliente(cliente1);
        if (!banco.validarDuplicados(cliente2)) {
            throw new RuntimeException("Error: debe detectar cliente duplicado por equals.");
        }
    }

    static void validarDuplicadoEmpleado() {
        Banco banco = new Banco("Banco Nacional");
        Empleado empleado1 = new Empleado(1, "Ana", "123", 500);
        Empleado empleado2 = new Empleado(1, "Ana", "123", 500);
        banco.agregarEmpleado(empleado1);
        if (!banco.validarDuplicados(empleado2)) {
            throw new RuntimeException("Error: debe detectar empleado duplicado por equals.");
        }
    }
}
