package DIP;

public class WhatsApp implements Notificacao {
    public void disparar(String mensagem){
        System.out.println("WhatsApp -> " + mensagem);
    }
}
