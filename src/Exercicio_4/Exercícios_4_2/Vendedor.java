package Exercicio_4.Exercícios_4_2;

public class Vendedor extends Usuario {
    private int quantidade;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha, false);
        this.quantidade = 0;
    }

    // Métodos exclusivos do Vendedor
    public void realizarVendas() {
        this.quantidade++;
        System.out.println("Venda registrada! Total de vendas de: " + this.quantidade);
    }

    public void consultarVendas() {
        System.out.println("O vendedor " + this.nome + "realizou " + this.quantidade + " vendas");
    }

    public int getQuantidade() {
        return this.quantidade;
    }
}
