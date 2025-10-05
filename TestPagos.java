public class TestPagos {
    public static void main(String[] args) {
        Pagable p1 = new TarjetaCredito("1234-5678");
        Pagable p2 = new Transferencia("Cuenta-001");
        Pagable p3 = new Efectivo();

        Pagable[] pagos = { p1, p2, p3 };

        for (Pagable p : pagos) {
            p.pagar(500.0);
        }
    }
}
