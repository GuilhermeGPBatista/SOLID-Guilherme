package OCP;

public class Caixa {
    public void receber(MeioPagamento meio, double valor){
        meio.cobrar(valor);
    }
}
