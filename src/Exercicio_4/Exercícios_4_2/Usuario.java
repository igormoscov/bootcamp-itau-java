package Exercicio_4.Exercícios_4_2;

public class Usuario {
    // Atributos comuns a todos os usuários
    protected String nome;
    protected String email;
    protected String senha;
    protected boolean administrador;

    // Construtor da classe mãe
    public Usuario(String nome, String email, String senha, boolean administrador) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.administrador = administrador;
    }

    // Métodos comuns a todos
    public void realizarLogin() {
        System.out.println(this.nome + " realizando login");
    }

    public void realizarLogoff() {
        System.out.println(this.nome + " saindo do sistema (logoff)");
    }

    public void alterarDados(String novoNome, String novoEmail) {
        this.nome = novoNome;
        this.email = novoEmail;
        System.out.println("Dados alterados com sucesso para: " + this.nome);

    }

    // Getters e Setters (apenas os que fazem sentido)
    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAdministrador() {
        return this.administrador;
    }
}
