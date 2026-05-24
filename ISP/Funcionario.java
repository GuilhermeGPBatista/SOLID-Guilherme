package ISP;

public class Funcionario implements IntPedido, IntEntrega {
    public void gerenciarPedido(){
        System.out.println("Funcionario gerenciou o pedido!");
    }
    public void gerenciarEntrega(){
        System.out.println("Funcionario gerenciou a entrega!");
    }
}
