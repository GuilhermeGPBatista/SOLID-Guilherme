public class Pedido {
    private String codigo;
    private double total;

    public Pedido(String codigo, double total){
        this.codigo = codigo;
        this.total = total;
    }

    public String getCodigo(){
        return codigo;
    }

    public double getTotal(){
        return total;
    }
}
