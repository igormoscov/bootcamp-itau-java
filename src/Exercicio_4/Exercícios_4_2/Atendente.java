package Exercicio_4.Exercícios_4_2;

public class Atendente extends Usuario {
    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha, false); // Sempre falso para admin
        this.valorEmCaixa = 0.0; // Caixa começa zerado
    }

    // Métodos exclusivos do Atendente
    public void receberPagamento(double valor) {
        this.valorEmCaixa += valor; // Soma o valor recebido ao que já tinha no caixa
        System.out.println("Pagamento de R$ " + valor + " recebido. Caixa atual: R$ " + this.valorEmCaixa);
    }

    public void fecharCaixa() {
        System.out.println("Fechando o caixa de " + this.nome + ". Valor total apurado: R$ " + this.valorEmCaixa);
        this.valorEmCaixa = 0.0; // Zera o caixa após fechar
    }

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }
}
