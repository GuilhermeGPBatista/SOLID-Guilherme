package OCP;

public class Cartao implements MeioPagamento {
    public void cobrar(double valor){
        System.out.println("Cobrado R$" + valor + " no cartao.");
    }
}
