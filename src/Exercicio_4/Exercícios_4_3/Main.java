package Exercicio_4.Exercícios_4_3;

public class Main {
    public static void main(String[] args) {
        // Criando e ajustando o Relógio Brasileiro (15:45:09)
        RelogioBrasileiro relogioBR = new RelogioBrasileiro();
        relogioBR.setHora(15);
        relogioBR.setMinuto(45);
        relogioBR.setSegundo(9);

        System.out.println("Horário no Brasil: " + relogioBR.getHoraFormatada());

        // Criando o Relógio Americano e sincronizando com o Brasileiro
        RelogioAmericano relogioEUA = new RelogioAmericano();
        relogioEUA.sincronizar(relogioBR); // Passando o relógio BR como parâmetro!

        System.out.println("Horário nos EUA (sincronizado): " + relogioEUA.getHoraFormatada());
        System.out.println("-----------------------------------");

        // Testando a trava de segurança do Relógio Americano
        System.out.println("Tentando colocar 18h direto no relógio americano:");
        relogioEUA.setHora(18); // Tem que dar erro de hora inválida!
    }
}

