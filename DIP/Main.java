package DIP;

public class Main {
    public static void main(String[] args) {
        Disparador d1 = new Disparador(new Email());
        Disparador d2 = new Disparador(new SMS());
        Disparador d3 = new Disparador(new WhatsApp());

        d1.avisar();
        d2.avisar();
        d3.avisar();
    }
}
