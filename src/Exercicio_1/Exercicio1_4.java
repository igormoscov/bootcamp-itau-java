import java.util.Scanner;

public class Exercicio1_4 {

    //Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome da primeira pessoa:");
        String nome1 = scanner.nextLine();
        System.out.printf("Idade de %s:", nome1);
        int idade = scanner.nextInt();

        scanner.nextLine();//Limmpa o enter que ficou preso no teclado

        System.out.println("Nome da segunda pessoa:");
        String nome2 = scanner.nextLine();
        System.out.printf("Idade de %s:", nome2);
        int idade2 = scanner.nextInt();

        int diferenca = Math.abs(idade - idade2);

        System.out.printf("A diferença de idade entre %s e %s é de %d anos.", nome1, nome2, diferenca);



    }
}
