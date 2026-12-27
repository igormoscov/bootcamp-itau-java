package Exercicio_4.Exercícios_4_1;

public class Main {
    public static void main(String[] args) {
        // Criando um ingresso normal (Inteira)
        Ingresso ingresso = new Ingresso(40.0, "Vingadores",true);
        System.out.println("Filme: " + ingresso.nomeDoFilme + " (" + ingresso.getTipoDoFilme() + ")");
        System.out.println("Valor: R$" + ingresso.getValor());
        System.out.println("---------------------------------------------------------");


        // Criando uma Meia Entrada
        MeiaEntrada meia = new MeiaEntrada(40.0, "Vingadores", true);
        System.out.println("Valor Meia Entrada: R$ " + meia.getValor());
        System.out.println("-----------------------------------");

        // Criando um Ingresso Família para 4 pessoas (tem que dar desconto de 5%)
        // 40 * 4 = 160. Com 5% de desconto = 152.0
        IngressoFamilia familia = new IngressoFamilia(40.0, "Vingadores", false, 4);
        System.out.println("Filme: " + familia.nomeDoFilme + " (" + familia.getTipoDoFilme() + ")");
        System.out.println("Valor Família (4 pessoas): R$ " + familia.getValor());
    }
}
