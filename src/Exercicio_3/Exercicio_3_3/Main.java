package Exercicio_3.Exercicio_3_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MaquinaBanho maquina = new MaquinaBanho();
        int opcao;

        do {
            System.out.println("\n--- CONTROLE DE BANHO PETSHOP ---");
            System.out.println("1 - Colocar pet na máquina");
            System.out.println("2 - Dar banho no pet");
            System.out.println("3 - Retirar pet da máquina");
            System.out.println("4 - Abastecer água (+2L)");
            System.out.println("5 - Abastecer shampoo (+2L)");
            System.out.println("6 - Verificar nível de água");
            System.out.println("7 - Verificar nível de shampoo");
            System.out.println("8 - Verificar se tem pet no banho");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> maquina.colocarPet();
                case 2 -> maquina.darBanho();
                case 3 -> maquina.retirarPet();
                case 4 -> maquina.abastecerAgua();
                case 5 -> maquina.abastecerShampoo();
                case 6 -> maquina.verificarAgua();
                case 7 -> maquina.verificarShampoo();
                case 8 -> maquina.verificarPetNoBanho();
                case 9 -> maquina.limparMaquina();
                case 0 -> System.out.println("Encerrando o sistema do petshop...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
