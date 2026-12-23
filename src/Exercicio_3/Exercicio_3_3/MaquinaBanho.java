package Exercicio_3.Exercicio_3_3;

public class MaquinaBanho {
    private int agua;
    private int shampoo;
    private boolean temPet;
    private boolean petLimpo;
    private boolean maquinaLimpa;

    public MaquinaBanho() {
        this.agua = 0;
        this.shampoo = 0;
        this.temPet = false;
        this.petLimpo = false;
        this.maquinaLimpa = true;
    }

    public void darBanho() {
        if (!this.temPet) {
            System.out.println("Não há nenhum pet na máquina para dar banho!");
            return;
        }
        if (this.petLimpo) {
            System.out.println("O pet que está na máquina já está limpo!");
            return;
        }
        if (this.agua < 10 || this.shampoo < 2) {
            System.out.println("Nível insuficiente de água (mín. 10L) ou shampoo (mín. 2L) para o banho!");
            return;
        }

        this.agua -= 10;
        this.shampoo -= 2;
        this.petLimpo = true;
        System.out.println("Banho realizado com sucesso! O pet está limpo.");
    }

    public void abastecerAgua() {
        if (this.agua >= 30) {
            System.out.println("O reservatório de água já está cheio (30L)!");
            return;
        }
        this.agua += 2;
        if (this.agua > 30) {
            this.agua = 30;
        }
        System.out.println("Abastecido +2L de água. Nível atual: " + this.agua + "L");
    }

    public void abastecerShampoo() {
        if (this.shampoo >= 10) {
            System.out.println("O reservatório de shampoo já está cheio (10L)!");
            return;
        }
        this.shampoo += 2;
        if (this.shampoo > 10) {
            this.shampoo = 10;
        }
        System.out.println("Abastecido +2L de shampoo. Nível atual: " + this.shampoo + "L");
    }

    public void verificarAgua() {
        System.out.println("Nível atual de água: " + this.agua + "L / 30L");
    }

    public void verificarShampoo() {
        System.out.println("Nível atual de shampoo: " + this.shampoo + "L / 10L");
    }

    public void verificarPetNoBanho() {
        if (this.temPet) {
            String status = this.petLimpo ? "limpo" : "sujo";
            System.out.println("Sim, há um pet na máquina (Status: " + status + ").");
        } else {
            System.out.println("A máquina está vazia no momento.");
        }
    }

    public void colocarPet() {
        if (this.temPet) {
            System.out.println("Já existe um pet na máquina! Retire-o antes de colocar outro.");
            return;
        }
        if (!this.maquinaLimpa) {
            System.out.println("A máquina está suja! É necessário limpá-la antes de colocar outro pet.");
            return;
        }

        this.temPet = true;
        this.petLimpo = false;
        System.out.println("Pet colocado na máquina com sucesso!");
    }

    public void retirarPet() {
        if (!this.temPet) {
            System.out.println("Não há nenhum pet na máquina para retirar!");
            return;
        }

        if (!this.petLimpo) {
            this.maquinaLimpa = false;
            System.out.println("Pet retirado ainda sujo! A máquina ficou suja e precisará ser limpa antes do próximo uso.");
        } else {
            System.out.println("Pet limpo retirado da máquina!");
        }

        this.temPet = false;
        this.petLimpo = false;
    }

    public void limparMaquina() {
        if (this.temPet) {
            System.out.println("Não é possível limpar a máquina com um pet dentro!");
            return;
        }
        if (this.maquinaLimpa) {
            System.out.println("A máquina já está limpa!");
            return;
        }
        if (this.agua < 3 || this.shampoo < 1) {
            System.out.println("Nível insuficiente de água (mín. 3L) ou shampoo (mín. 1L) para limpar a máquina!");
            return;
        }

        this.agua -= 3;
        this.shampoo -= 1;
        this.maquinaLimpa = true;
        System.out.println("Máquina limpa e pronta para o próximo pet!");
    }
}
