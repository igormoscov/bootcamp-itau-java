package Exercicio_3.Exercicio_3_1;

public class Conta {
    private double saldo;
    private double chequeEspecial;
    private double chequeEspecialDisponivel;


    public Conta(double saldo) {
        this.saldo = saldo;
        System.out.println("Seu Deposito Inicial foi: R$" + saldo);


        if (saldo <= 500) {
            this.chequeEspecial = 50;
            System.out.println("Seu cheque especial foi: R$50,00");
        } else if (saldo > 500) {
            this.chequeEspecial = saldo * 0.5;
            System.out.println("Seu cheque especial foi: R$" + chequeEspecial);
        }

        this.chequeEspecialDisponivel = this.chequeEspecial;
    }

    public void ConsultaSaldo() {
        System.out.println("Seu saldo atual é: R$" + this.saldo);
    }

    public void Deposita(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }

        if (this.chequeEspecialDisponivel < this.chequeEspecial) {
            double usado = this.chequeEspecial - this.chequeEspecialDisponivel;
            double taxa = usado * 0.2;
            double divida = usado + taxa;

            if (valor >= divida) {
                double sobra = valor - divida;
                this.chequeEspecialDisponivel = this.chequeEspecial;
                this.saldo += sobra;
                System.out.println("Cheque especial e taxa de R$" + taxa + " quitados!");
            } else {
                double abatidoCheque = Math.min(usado, valor);
                this.chequeEspecialDisponivel += abatidoCheque;
                System.out.println("Depósito parcial aplicado ao cheque especial (dívida total com 20%: R$" + divida + ").");
            }
        } else {
            this.saldo += valor;
        }

        System.out.println("Seu saldo é: R$" + this.saldo);
    }

    public void SacarDinheiro(double valor) {
        /*
        this.saldo -= valor;
        System.out.println("Seu saldo é: R$" + this.saldo);
        */
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Seu saldo é: R$" + this.saldo);
        } else if (valor <= this.saldo + this.chequeEspecialDisponivel) {
            double restante = valor - this.saldo;
            this.saldo = 0;
            this.chequeEspecialDisponivel -= restante;
            System.out.println("Seu saldo é: R$" + this.saldo);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public void ConsultaChequeEspecial() {
        System.out.println("Seu cheque especial é: R$" + this.chequeEspecial + "\nResta: R$" + this.chequeEspecialDisponivel);
    }

    public void Boleto(double pagar) {
        double totalAntes = this.saldo + this.chequeEspecialDisponivel;
        SacarDinheiro(pagar);
        double totalDepois = this.saldo + this.chequeEspecialDisponivel;
        if(totalDepois < totalAntes) {
            System.out.println("Seu Boleto foi pago com sucesso!");
        }else{
            System.out.println("Saldo insuficiente");
        }
    }

    public void VerificaUsoChequeEspecial() {
        if (this.chequeEspecialDisponivel < this.chequeEspecial) {
            double usado = this.chequeEspecial - this.chequeEspecialDisponivel;
            double taxa = usado * 0.2;
            double divida = usado + taxa;
            System.out.println("Você está usando o cheque especial!");
            System.out.println("Valor usado: R$ " + usado);
            System.out.println("Taxa (20%): R$ " + taxa);
            System.out.println("Dívida total: R$ " + divida);
        } else {
            System.out.println("Você não está usando o cheque especial!");
        }
    }


}
