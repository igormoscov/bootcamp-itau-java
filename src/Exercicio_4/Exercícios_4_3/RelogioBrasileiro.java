package Exercicio_4.Exercícios_4_3;

public class RelogioBrasileiro extends Relogio {

    @Override
    public void sincronizar(Relogio outroRelogio) {
        // Extrai os dados de qualquer relógio que chegar aqui e salva neste
        this.setHora(outroRelogio.getHora());
        this.setMinuto(outroRelogio.getMinuto());
        this.setSegundo(outroRelogio.getSegundo());
    }
}

