package ISP;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.gerenciarPedido();
        funcionario.gerenciarEntrega();

        Supervisor supervisor = new Supervisor();
        supervisor.gerenciarPedido();
        supervisor.gerenciarEntrega();
        supervisor.relatar();
        supervisor.notificar();
    }
}
