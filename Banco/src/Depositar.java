public class Depositar {

    //private double deposito=0;
    private double saldo=0;
    //private double saldoTotal=0;



    public double getSaldo() {
        return saldo;
    }

    
    public double total(double cantidad ){

        if(cantidad>0){
            saldo+=cantidad;
            System.out.println("Depósito realizado. Saldo actual: " + saldo);
        }else{
            System.out.println("Cantidad inválida. No se puede depositar.");

        }return saldo;
    }

}
