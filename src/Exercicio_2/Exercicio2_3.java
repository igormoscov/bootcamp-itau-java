package Exercicio_2;

import java.util.Scanner;

public class Exercicio2_3 {

    /*Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente;*/
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero (Menor):");
        int num1 = scanner.nextInt();

        System.out.println("Digite o segundo numero (Maior):");
        int num2 = scanner.nextInt();

        scanner.nextLine(); //Limpa o enter antes de ler texto

        System.out.println("Escolha (Par ou Impar):)");
        String opcao = scanner.nextLine();

        for (int i = num2; i >= num1; i--) {
            if (opcao.equalsIgnoreCase("par") && i % 2 == 0) {
                System.out.println(i);
            } else if (opcao.equalsIgnoreCase("impar") && i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
}
