package Exercicio_3.Exercicio_3_2;

public class Carro {
    private boolean carroLigado;
    private int velocidade;
    private int marchaAtual;

    public Carro() {
        this.carroLigado = false;
        this.velocidade = 0;
        this.marchaAtual = 0;
    }

    public void ligar() {
        if (this.carroLigado) {
            System.out.println("O carro já está ligado!");
            return;
        }
        this.carroLigado = true;
        System.out.println("Carro ligado!");
    }

    public void desligar() {
        if (!this.carroLigado) {
            System.out.println("O carro já está desligado!");
            return;
        }
        if (this.marchaAtual == 0 && this.velocidade == 0) {
            this.carroLigado = false;
            System.out.println("Carro desligado!");
        } else {
            System.out.println("Para desligar, coloque em ponto morto (marcha 0) e pare o carro (0 km/h)!");
        }
    }

    public void acelerar() {
        if (!this.carroLigado) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        if (this.marchaAtual == 0) {
            System.out.println("O carro está em ponto morto. Engate a 1ª marcha para acelerar!");
            return;
        }
        if (this.velocidade >= 120) {
            System.out.println("Velocidade máxima (120 km/h) atingida!");
            return;
        }

        int proximaVelocidade = this.velocidade + 1;
        if (velocidadePermitidaNaMarcha(proximaVelocidade, this.marchaAtual)) {
            this.velocidade = proximaVelocidade;
            System.out.println("Acelerando... Velocidade atual: " + this.velocidade + " km/h");
        } else {
            System.out.println("Limite da " + this.marchaAtual + "ª marcha atingido! Passe para a próxima marcha.");
        }
    }

    public void diminuirVelocidade() {
        if (!this.carroLigado) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        if (this.velocidade <= 0) {
            System.out.println("O carro já está parado (0 km/h)!");
            return;
        }

        int proximaVelocidade = this.velocidade - 1;
        if (velocidadePermitidaNaMarcha(proximaVelocidade, this.marchaAtual)) {
            this.velocidade = proximaVelocidade;
            System.out.println("Reduzindo... Velocidade atual: " + this.velocidade + " km/h");
        } else {
            System.out.println("Velocidade muito baixa para a " + this.marchaAtual + "ª marcha! Reduza a marcha primeiro.");
        }
    }

    public void trocarMarcha(int novaMarcha) {
        if (!this.carroLigado) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        if (novaMarcha < 0 || novaMarcha > 6) {
            System.out.println("Marcha inválida! Escolha entre 0 (ponto morto) e 6.");
            return;
        }
        if (Math.abs(novaMarcha - this.marchaAtual) != 1) {
            System.out.println("Não é permitido pular marchas! Você está na marcha " + this.marchaAtual + ".");
            return;
        }
        if (!velocidadePermitidaNaMarcha(this.velocidade, novaMarcha)) {
            System.out.println("A velocidade atual (" + this.velocidade + " km/h) não é compatível com a marcha " + novaMarcha + ".");
            return;
        }

        this.marchaAtual = novaMarcha;
        System.out.println("Marcha alterada para: " + this.marchaAtual);
    }

    public void virar(String direcao) {
        if (!this.carroLigado) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        if (!direcao.equalsIgnoreCase("esquerda") && !direcao.equalsIgnoreCase("direita")) {
            System.out.println("Direção inválida! Digite 'esquerda' ou 'direita'.");
            return;
        }
        if (this.velocidade >= 1 && this.velocidade <= 40) {
            System.out.println("O carro virou para a " + direcao.toLowerCase() + ".");
        } else {
            System.out.println("A velocidade atual (" + this.velocidade + " km/h) não permite fazer a curva (permitido entre 1 e 40 km/h).");
        }
    }

    public void verificarVelocidade() {
        if (!this.carroLigado) {
            System.out.println("O carro está desligado!");
            return;
        }
        System.out.println("Velocidade atual: " + this.velocidade + " km/h | Marcha atual: " + this.marchaAtual);
    }

    private boolean velocidadePermitidaNaMarcha(int vel, int marcha) {
        return switch (marcha) {
            case 0 -> vel == 0;
            case 1 -> vel >= 0 && vel <= 20;
            case 2 -> vel >= 21 && vel <= 40;
            case 3 -> vel >= 41 && vel <= 60;
            case 4 -> vel >= 61 && vel <= 80;
            case 5 -> vel >= 81 && vel <= 100;
            case 6 -> vel >= 101 && vel <= 120;
            default -> false;
        };
    }
}
