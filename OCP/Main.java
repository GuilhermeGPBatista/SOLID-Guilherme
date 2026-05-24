package OCP;

public class Main {
    public static void main(String[] args) {
        Caixa caixa = new Caixa();

        caixa.receber(new Cartao(), 60);
        caixa.receber(new Pix(), 40);
        caixa.receber(new Dinheiro(), 25);
    }
}
