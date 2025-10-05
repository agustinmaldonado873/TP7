public class TestFiguras {
    public static void main(String[] args) {
        FiguraGeometrica f1 = new Circulo("Circulo", 3.0);
        FiguraGeometrica f2 = new Rectangulo("Rectangulo", 4.0, 2.5);

        FiguraGeometrica[] figuras = { f1, f2 };

        for (FiguraGeometrica f : figuras) {
            System.out.println("Figura: " + f.getNombre() + " | area = " + f.calcularArea());
        }
    }
}
