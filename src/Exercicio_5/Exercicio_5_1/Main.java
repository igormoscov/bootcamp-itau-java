package Exercicio_5.Exercicio_5_1;

public class Main {
    public static void main(String[] args) {
        Marketing sms = new Sms();
        Marketing email = new Email();
        Marketing rede = new RedeSociais();
        Marketing what = new WhatsApp();

        String mensagem = "Promoção de fim de ano imperdivel! VEM COMPRAR";


        sms.enviarMensagem(mensagem);
        email.enviarMensagem(mensagem);
        rede.enviarMensagem(mensagem);
        what.enviarMensagem(mensagem);


    }
}
