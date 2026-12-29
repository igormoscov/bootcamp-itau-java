package Exercicio_5.Exercicio_5_1;

public class WhatsApp implements Marketing {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Ola você esta recebendo um WhatsApp: " + mensagem);
    }
}
