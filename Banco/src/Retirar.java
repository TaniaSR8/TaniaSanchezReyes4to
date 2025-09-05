public class Retirar {


    private double saldo=0;


    public double getSaldo() {
        return saldo;
    }

    public double totalRetirar(double cantidad){
        saldo-=cantidad;
        return saldo;

    }



}
