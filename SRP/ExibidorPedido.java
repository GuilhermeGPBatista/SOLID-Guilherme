public class ExibidorPedido {
    public void exibir(Pedido pedido){
        System.out.println("Codigo: " + pedido.getCodigo());
        System.out.println("Total: R$" + pedido.getTotal());
    }
}
