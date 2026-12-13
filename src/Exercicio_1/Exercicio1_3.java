import java.util.Scanner;

public class Exercicio1_3 {
    //Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a base do retângulo");
        double base = input.nextDouble();

        System.out.println("Digite a altura do retângulo:");
        double altura = input.nextDouble();

        double area = base * altura;


        System.out.println("A área do retângulo é: %.1f ".formatted(area));


    }
}
