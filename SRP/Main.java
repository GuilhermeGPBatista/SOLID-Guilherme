public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-01", 87.0);

        RepositorioPedido repositorio = new RepositorioPedido();
        ExibidorPedido exibidor = new ExibidorPedido();

        repositorio.salvar(pedido);
        exibidor.exibir(pedido);
    }
}
