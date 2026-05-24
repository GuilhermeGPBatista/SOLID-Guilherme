package OCP;

public class Dinheiro implements MeioPagamento {
    public void cobrar(double valor){
        System.out.println("Cobrado R$" + valor + " em dinheiro.");
    }
}
