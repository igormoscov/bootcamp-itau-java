import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        // Ler o que o usuário digita no teclado (Scanner)

        Scanner input = new Scanner(System.in); //  Liga o leitor do teclado

        System.out.println("Digite seu nome: ");
        String nome = input.nextLine(); // Lê um texto String

        System.out.println("Digite sua idade: ");
        int idade = input.nextInt(); // Lê um número inteiro

        System.out.println("Ola " + nome + " você tem " + idade + " anos.");


    }
}
