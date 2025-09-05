//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Depositar deposito = new Depositar();
        Retirar retiro = new Retirar();
        Consultar consul = new Consultar();

        deposito.setDepositar(500);
        consul.consultar(deposito.getSaldo());
        retiro.setSaldo(dep.getSaldo());
        retiro.setRetirar(200);
        consul.consulta(retito.getSaldo());
        deposito.setDepositar(300);
        consul.consulta(deposito.getSaldo());

    }
}