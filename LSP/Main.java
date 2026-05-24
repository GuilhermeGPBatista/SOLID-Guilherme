package LSP;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Pizza();
        Produto p2 = new Hamburguer();
        Produto p3 = new Bebida();

        System.out.println(p1.descrever());
        System.out.println(p2.descrever());
        System.out.println(p3.descrever());
    }
}
