public class TestEmpleados {
    public static void main(String[] args) {
        Empleado e1 = new EmpleadoPlanta("Ana", 1000, 200);
        Empleado e2 = new EmpleadoTemporal("Luis", 50, 20);

        Empleado[] empleados = { e1, e2 };

        for (Empleado e : empleados) {
            System.out.println("Empleado: " + e.getNombre() + " | Pago = " + e.calcularPago());

            if (e instanceof EmpleadoPlanta) {
                System.out.println("Es un empleado de planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("Es un empleado temporal");
            }
        }
    }
}

