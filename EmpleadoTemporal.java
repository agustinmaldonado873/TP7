public class EmpleadoTemporal extends Empleado {
    private int diasTrabajados;

    public EmpleadoTemporal(String nombre, double salario, int diasTrabajados) {
        super(nombre, salario);
        this.diasTrabajados = diasTrabajados;
    }

    @Override
    public double calcularPago() {
        return getSalario() * diasTrabajados;
    }
}
