public class Consultar {

  private double saldo = 0;

    public double getSaldo() {
        return saldo;
    }


    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void consulta(double saldo){
        System.out.println("Esta es la cantidad actual "+saldo);
    }


}
