import java.util.Scanner;

public class Exercicio1_2 {

    //Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela fórmula: área=lado X lado
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o tamanho do quadrado lado a lado: ");
        float lado = input.nextFloat();

        float area = lado * lado;

        System.out.println("Area do quadrado é: %.1f ".formatted(area));
    }
}
