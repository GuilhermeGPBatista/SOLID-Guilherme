package DIP;

public class Disparador {
    private Notificacao notificacao;

    public Disparador(Notificacao notificacao){
        this.notificacao = notificacao;
    }

    public void avisar(){
        notificacao.disparar("Pedido pronto!");
    }
}
