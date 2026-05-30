PROYECTO BANCO - HERENCIA SEGUN ORDEN DE LAS IMAGENES

Incluye:
- Cuenta abstracta.
- CuentaAhorro extends Cuenta.
- CuentaCorriente extends Cuenta.
- TarjetaCredito extends Cuenta.
- Constructores sobrecargados usando super().
- Metodos deposito() y retiro() sobrescritos.
- Metodo calculoInteres() en CuentaAhorro.
- Metodo toString() sobrescrito con el formato pedido.
- equals() implementado en Cliente y Empleado.
- validarDuplicados() implementado en Banco para Cliente y Empleado.

Para ejecutar desde CMD dentro de la carpeta ProyectoBancoEjecutable:
java -jar ProyectoBanco_Herencia_Orden.jar

Para compilar manualmente:
javac -encoding UTF-8 -d out $(find src test -name "*.java")
