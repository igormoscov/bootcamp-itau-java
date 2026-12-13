import java.util.Scanner;

public class Exercicio2_1 {

    //Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println("Resultado da sua tabuada: %d X %d = %d".formatted(numero,i,resultado));

        }

    }
}
