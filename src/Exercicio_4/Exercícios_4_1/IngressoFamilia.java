package Exercicio_4.Exercícios_4_1;

public class IngressoFamilia extends Ingresso{
    private double numeroDePessoas;

    public IngressoFamilia(double numeroDePessoas, String nomeDoFilme, boolean dublado, double valor) {
        super(valor,nomeDoFilme,dublado);
        this.numeroDePessoas = numeroDePessoas;

    }
    @Override
    public double getValor() {
        double valor = this.valor * this.numeroDePessoas;

        if(this.numeroDePessoas > 3){
            valor = valor * 0.95;
        }
        return valor;
    }
}
