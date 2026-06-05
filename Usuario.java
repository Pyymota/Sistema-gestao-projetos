package model;

/**
 * Classe que representa um Usuário do sistema.
 * Cada usuário possui um perfil: ADMINISTRADOR, GERENTE ou COLABORADOR.
 */
public class Usuario {

    // Atributos
    private int id;
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;
    private String perfil; // ADMINISTRADOR, GERENTE, COLABORADOR

    // Construtor
    public Usuario(int id, String nomeCompleto, String cpf, String email,
                   String cargo, String login, String senha, String perfil) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }

    // Representação em texto para salvar em arquivo
    public String toFileString() {
        return id + ";" + nomeCompleto + ";" + cpf + ";" + email + ";" +
               cargo + ";" + login + ";" + senha + ";" + perfil;
    }

    // Recria um Usuario a partir de uma linha do arquivo
    public static Usuario fromFileString(String linha) {
        String[] dados = linha.split(";");
        return new Usuario(
            Integer.parseInt(dados[0]), dados[1], dados[2],
            dados[3], dados[4], dados[5], dados[6], dados[7]
        );
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nomeCompleto + " | " + perfil + " | " + email;
    }
}
