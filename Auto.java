public class Auto extends Vehiculo {

    public Auto(String marca, String modelo) {
        super(marca, modelo); // llama al constructor de Vehiculo
    }

    @Override
    public void arrancar() {
        System.out.println("El auto " + getMarca() + " " + getModelo() + " arranca con llave.");
    }
}

