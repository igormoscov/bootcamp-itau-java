import java.time.Year;
import java.util.Scanner;

public class Exercicio1_1 {

    //Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int anoAtual = Year.now().getValue();

        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o ano que você nasceu: ");
        int anoNascimento = scanner.nextInt();
        int idade = anoAtual - anoNascimento;


        System.out.println("Ola, %s você tem %d anos!".formatted(nome,idade));

        //Concluido!


    }
}
