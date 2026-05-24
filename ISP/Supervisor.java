package ISP;

public class Supervisor implements IntPedido, IntEntrega, IntRelatorio, IntNotificacao {
    public void gerenciarPedido(){
        System.out.println("Supervisor gerenciou o pedido!");
    }
    public void gerenciarEntrega(){
        System.out.println("Supervisor gerenciou a entrega!");
    }
    public void relatar(){
        System.out.println("Supervisor gerou o relatorio!");
    }
    public void notificar(){
        System.out.println("Supervisor enviou a notificacao!");
    }
}
