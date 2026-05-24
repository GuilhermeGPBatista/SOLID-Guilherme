package DIP;

public class Email implements Notificacao {
    public void disparar(String mensagem){
        System.out.println("Email -> " + mensagem);
    }
}
