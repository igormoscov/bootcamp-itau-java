package Exercicio_4.Exercícios_4_1;

public class Ingresso {
    protected double valor;
    protected String nomeDoFilme;
    protected boolean dublado;

    public Ingresso(double valor, String nomeDoFilme, boolean dublado) {
        this.valor = valor;
        this.nomeDoFilme = nomeDoFilme;
        this.dublado = dublado;
    }
    public double getValor() {
        return this.valor;
    }
    public String getTipoDoFilme() {
        return this.dublado ? "Dublado" : "Legendado";
    }
}
