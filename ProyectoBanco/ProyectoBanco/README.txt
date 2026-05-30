Proyecto Banco corregido y listo para correr

Incluye herencia de cuentas:
- Cuenta: clase base con numeroCuenta, saldo, depositar y retirar.
- CuentaAhorro: hereda de Cuenta y agrega tasaInteres + aplicarInteres().
- CuentaCorriente: hereda de Cuenta y agrega limiteSobregiro + retiro con sobregiro.

Como ejecutar desde CMD o terminal:
1. Entrar a la carpeta ProyectoBancoEjecutable
2. Ejecutar:
   java -jar ProyectoBancoEjecutable.jar

Como compilar manualmente:
   javac -encoding UTF-8 -d out src/ec/edu/uce/miBanco/*.java test/ec/edu/uce/miBanco/*.java

Pruebas incluidas:
   java -cp out ec.edu.uce.miBanco.BancoTest
   java -cp out ec.edu.uce.miBanco.ClienteTest
   java -cp out ec.edu.uce.miBanco.CuentaTest
   java -cp out ec.edu.uce.miBanco.CuentaHerenciaTest
