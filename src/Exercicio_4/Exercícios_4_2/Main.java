package Exercicio_4.Exercícios_4_2;

public class Main {
    public static void main(String[] args) {
        // 1. Testando o Gerente
        Gerente gerente = new Gerente("Carlos", "carlos@loja.com", "1234");
        gerente.realizarLogin(); // Método herdado da mãe
        System.out.println("É admin? " + gerente.isAdministrador());
        gerente.gerarRelatorio(); // Método próprio
        gerente.realizarLogoff();
        System.out.println("-----------------------------------");

        // 2. Testando o Vendedor
        Vendedor vendedor = new Vendedor("Ana", "ana@loja.com", "abcd");
        vendedor.realizarLogin();
        System.out.println("É admin? " + vendedor.isAdministrador());
        vendedor.realizarVendas();
        vendedor.realizarVendas();
        vendedor.consultarVendas();
        System.out.println("-----------------------------------");

        // 3. Testando o Atendente
        Atendente atendente = new Atendente("Lucas", "lucas@loja.com", "9999");
        atendente.realizarLogin();
        System.out.println("É admin? " + atendente.isAdministrador());
        atendente.receberPagamento(150.50);
        atendente.receberPagamento(49.50);
        atendente.fecharCaixa();
    }
}