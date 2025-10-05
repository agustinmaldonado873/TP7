public class TestVehiculo {
    public static void main(String[] args) {
        Vehiculo miVehiculo = new Vehiculo("Genérico", "2020");
        miVehiculo.arrancar();

        Vehiculo miAuto = new Auto("Toyota", "Corolla");
        miAuto.arrancar(); // polimorfismo: aunque es Vehiculo, se ejecuta el método de Auto
    }
}

