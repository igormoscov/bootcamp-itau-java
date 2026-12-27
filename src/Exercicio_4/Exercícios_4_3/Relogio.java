package Exercicio_4.Exercícios_4_3;

// A palavra 'abstract' impede que alguém dê 'new Relogio()'.
// Ela serve apenas de molde para os relógios reais (Brasileiro e Americano).
public abstract class Relogio {
    protected int hora;
    protected int minuto;
    protected int segundo;

    // Getters e Setters com as regras de validação de um relógio
    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
        } else {
            System.out.println("Hora inválida! Deve ser entre 0 e 23.");
        }
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        if (minuto >= 0 && minuto <= 59) {
            this.minuto = minuto;
        } else {
            System.out.println("Minuto inválido! Deve ser entre 0 e 59.");
        }
    }

    public int getSegundo() {
        return segundo;
    }

    public void setSegundo(int segundo) {
        if (segundo >= 0 && segundo <= 59) {
            this.segundo = segundo;
        } else {
            System.out.println("Segundo inválido! Deve ser entre 0 e 59.");
        }
    }

    // Método que formata a hora no padrão HH:MM:SS (ex: 09:05:02)
    public String getHoraFormatada() {
        return String.format("%02d:%02d:%02d", this.hora, this.minuto, this.segundo);
    }

    // Método Abstrato: não tem código { } aqui!
    // Ele apenas obriga toda classe filha a criar a sua própria versão dele.
    public abstract void sincronizar(Relogio outroRelogio);
}


