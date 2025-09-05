public class Depositar {

    //private double deposito=0;
    private double saldo=0;
    //private double saldoTotal=0;



    public double getSaldo() {
        return saldo;
    }

    public double total(double cantidad ){
        saldo+=cantidad;
        return saldo;
    }

}
