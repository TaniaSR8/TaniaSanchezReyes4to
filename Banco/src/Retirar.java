public class Retirar {


    private double saldo=0;


    public double getSaldo() {
        return saldo;
    }

    public double retirar(double cantidad){
        if(cantidad>0 && cantidad<=saldo){
            saldo=-cantidad;
            System.out.println("Retiro realizado, este es el saldo actual: " + saldo);
        }else{
            System.out.println("Saldo insuficiente. No se puede retirar.");
        }return saldo;

    }



}
