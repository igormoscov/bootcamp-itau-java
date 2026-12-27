package Exercicio_4.Exercícios_4_1;

public class MeiaEntrada extends Ingresso {
    public MeiaEntrada(double valor, String nomeDoFilme, boolean dublado) {
        super(valor,nomeDoFilme,dublado);
    }
    @Override
    public double getValor() {
        return this.valor /2;
    }
}
