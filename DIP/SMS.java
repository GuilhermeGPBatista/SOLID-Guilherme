package DIP;

public class SMS implements Notificacao {
    public void disparar(String mensagem){
        System.out.println("SMS -> " + mensagem);
    }
}
