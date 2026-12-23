package Exercicio_3.Exercicio_3_1;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("Para abrir uma conta é preciso um deposito inicial digite o valor que você quer deposita na abertura de sua conta:");
        double depositoInicial = scanner.nextDouble();
        Conta conta = new Conta(depositoInicial);


        do {
            System.out.println("\nSeja bem vindo a sua conta! em que podemos te ajuda!" +
                    "\nEscolha uma das opções abaixo:" +
                    "\n\nConsulta Saldo - (Digite 1))" +
                    "\nConsulta Cheque Especial - (Digite 2))" +
                    "\nDeposita Dinheiro - (Digite 3))" +
                    "\nSacar Dinheiro - (Digite 4))" +
                    "\nPagar Boleto - (Digite 5))" +
                    "\nVerificar Se A Conta Usa Cheque Especial - (Digite 6))" +
                    "\nSair - (Digite 0)");
            opcao = scanner.nextInt();


            switch (opcao) {
                case 1 -> conta.ConsultaSaldo();
                case 2 -> conta.ConsultaChequeEspecial();
                case 3 -> {
                    System.out.println("Digite o valor que você quer deposita:");
                    double depositaDinheiro = scanner.nextDouble();
                    conta.Deposita(depositaDinheiro);
                }
                case 4 -> {
                    System.out.println("Digite o valor que você quer sacar:");
                    double sacarDinheiro = scanner.nextDouble();
                    conta.SacarDinheiro(sacarDinheiro);
                }
                case 5 -> {
                    System.out.println("Digite o valor para pagar o boleto:");
                    double valorPagar = scanner.nextDouble();
                    conta.Boleto(valorPagar);
                }
                case 6 -> conta.VerificaUsoChequeEspecial();
                case 0 -> System.out.println("Saindo....");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
