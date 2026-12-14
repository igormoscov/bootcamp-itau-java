package Desafios;

import java.util.Scanner;

//Desafios de Código sobre Fundamentos do Java no Setor Bancário
//Validacao de Operacao Bancaria em Java
public class ValidacaoOperacaoBancaria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();

        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        // Compare a entrada com os tres codigos permitidos.
        boolean operacaoValida = false;


        // TODO: atualize a variavel operacaoValida para true se a operacao for DEPOSITO, SAQUE ou TRANSFERENCIA.

        //System.out.println(operacaoValida ? "VALID" : "INVALID");

        if (operacao.equals("DEPOSITO") || operacao.equals("SAQUE") || operacao.equals("TRANSFERENCIA")) {
            operacaoValida = true;
            System.out.println("VALID");
        } else {
            System.out.println("INVALID");
        }

        scanner.close();


    }


}
