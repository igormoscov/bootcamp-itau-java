package Exercicio_4.Exercícios_4_3;

public class RelogioAmericano extends Relogio {

    @Override
    public void setHora(int hora) {
        // Regra americana: apenas de 1 a 12
        if (hora >= 1 && hora <= 12) {
            this.hora = hora;
        } else {
            System.out.println("Hora inválida no padrão americano! Deve ser entre 1 e 12.");
        }
    }

    @Override
    public void sincronizar(Relogio outroRelogio) {
        int horaRecebida = outroRelogio.getHora();

        // Fazendo a conversão caso venha uma hora no formato brasileiro (0 a 23)
        if (horaRecebida == 0) {
            horaRecebida = 12; // Meia-noite (00h) vira 12h no padrão americano
        } else if (horaRecebida > 12) {
            horaRecebida = horaRecebida - 12; // Ex: 15h - 12 = 3h
        }

        this.setHora(horaRecebida);
        this.setMinuto(outroRelogio.getMinuto());
        this.setSegundo(outroRelogio.getSegundo());
    }
}

