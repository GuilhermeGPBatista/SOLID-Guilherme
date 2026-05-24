package OCP;

public class Pix implements MeioPagamento {
    public void cobrar(double valor){
        System.out.println("Cobrado R$" + valor + " via PIX.");
    }
}
