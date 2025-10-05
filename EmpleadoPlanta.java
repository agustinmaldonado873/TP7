public class EmpleadoPlanta extends Empleado {
    private double bono;

    public EmpleadoPlanta(String nombre, double salario, double bono) {
        super(nombre, salario);
        this.bono = bono;
    }

    @Override
    public double calcularPago() {
        return getSalario() + bono;
    }
}
