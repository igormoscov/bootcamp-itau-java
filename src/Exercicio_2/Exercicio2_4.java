package Exercicio_2;

import java.util.Scanner;

public class Exercicio2_4 {

    //Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o número inicial (divisor):");
        int n1 = input.nextInt();

        while (true) {
            System.out.println("Digite outro número:");
            int n2 = input.nextInt();

            if (n1 < n2) {
                System.out.println("Número menor que inicial, ignorado.");
                continue; //Volta direto para o inicio do while
            }
            if (n1 % n2 != 0) {
                System.out.println("Resto diferente de 0! Encerrando...");
                break; //Quebra o loop e encerra o programa
            }

            System.out.println("%d é dividir por %d. continue!".formatted(n1, n2));
        }

    }
}
