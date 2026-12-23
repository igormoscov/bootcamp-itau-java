package Exercicio_3.Exercicio_3_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Carro carro = new Carro();
        int opcao;

        do {
            System.out.println("\n--- CONTROLE DO CARRO ---");
            System.out.println("1 - Ligar");
            System.out.println("2 - Desligar");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Diminuir velocidade");
            System.out.println("5 - Trocar marcha");
            System.out.println("6 - Virar (esquerda/direita)");
            System.out.println("7 - Verificar velocidade e marcha");
            System.out.println("0 - Sair do programa");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> carro.ligar();
                case 2 -> carro.desligar();
                case 3 -> carro.acelerar();
                case 4 -> carro.diminuirVelocidade();
                case 5 -> {
                    System.out.print("Informe a marcha desejada (0 a 6): ");
                    int marcha = sc.nextInt();
                    carro.trocarMarcha(marcha);
                }
                case 6 -> {
                    System.out.print("Para qual lado deseja virar (esquerda/direita)? ");
                    String direcao = sc.next();
                    carro.virar(direcao);
                }
                case 7 -> carro.verificarVelocidade();
                case 0 -> System.out.println("Encerrando o simulador...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
