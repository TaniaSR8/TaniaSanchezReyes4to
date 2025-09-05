public class Depositar {

    private double saldo = 0;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito realizado. Saldo actual: " + saldo);
        } else {
            System.out.println("Cantidad inválida.");
        }
        return saldo;
    }
}
