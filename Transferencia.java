public class Transferencia implements Pagable {
    private String cuenta;

    public Transferencia(String cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pago de " + monto + " por transferencia desde la cuenta " + cuenta);
    }
}

