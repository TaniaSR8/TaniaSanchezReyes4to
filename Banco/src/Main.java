//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {

        Depositar deposito = new Depositar();
        Retirar retiro = new Retirar();
        Consultar consul = new Consultar();


        deposito.depositar(500);
        consul.setSaldo(deposito.getSaldo());
        consul.consulta();
        retiro.setSaldo(deposito.getSaldo());
        retiro.retirar(200);
        consul.setSaldo(retiro.getSaldo());
        consul.consulta();
        deposito.setSaldo(retiro.getSaldo());
        deposito.depositar(300);
        consul.setSaldo(deposito.getSaldo());
        consul.consulta();
    }
}
