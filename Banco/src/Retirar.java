public class Retirar {

    private double saldo = 0;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Retiro realizado. este es el saldo actual: " + saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
        return saldo;
    }
}
