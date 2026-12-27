package Exercicio_4.Exercícios_4_2;

public class Gerente extends Usuario {
    // Recebe apenas nome, email e senha, e já fixa 'true' no super()
    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    // Métodos exclusivos do Gerente
    public void gerarRelatorio() {
        System.out.println("Gerente " + this.nome + " gerou o relatorio financeiro completo.");
    }

    public void consultaVendas() {
        System.out.println("Gerente " + this.nome + " consulta de vendas");
    }
}
