public class TestAnimales {
    public static void main(String[] args) {
        Animal[] animales = { new Perro(), new Gato(), new Vaca() };

        for (Animal a : animales) {
            a.hacerSonido(); // polimorfismo: ejecuta el metodo propio de cada subclase
        }
    }
}
