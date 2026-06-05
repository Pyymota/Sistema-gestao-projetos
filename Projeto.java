package model;

/**
 * Classe que representa um Projeto no sistema.
 * Um projeto possui um gerente responsável e um status definido.
 */
public class Projeto {

    // Status possíveis de um projeto
    public static final String PLANEJADO    = "PLANEJADO";
    public static final String EM_ANDAMENTO = "EM_ANDAMENTO";
    public static final String CONCLUIDO    = "CONCLUIDO";
    public static final String CANCELADO    = "CANCELADO";

    // Atributos
    private int id;
    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataTerminoPrevista;
    private String status;
    private int idGerente; // ID do usuário gerente responsável

    // Construtor
    public Projeto(int id, String nome, String descricao, String dataInicio,
                   String dataTerminoPrevista, String status, int idGerente) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = status;
        this.idGerente = idGerente;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDataInicio() { return dataInicio; }
    public void setDataInicio(String dataInicio) { this.dataInicio = dataInicio; }

    public String getDataTerminoPrevista() { return dataTerminoPrevista; }
    public void setDataTerminoPrevista(String d) { this.dataTerminoPrevista = d; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getIdGerente() { return idGerente; }
    public void setIdGerente(int idGerente) { this.idGerente = idGerente; }

    // Representação em texto para salvar em arquivo
    public String toFileString() {
        return id + ";" + nome + ";" + descricao + ";" + dataInicio + ";" +
               dataTerminoPrevista + ";" + status + ";" + idGerente;
    }

    // Recria um Projeto a partir de uma linha do arquivo
    public static Projeto fromFileString(String linha) {
        String[] dados = linha.split(";");
        return new Projeto(
            Integer.parseInt(dados[0]), dados[1], dados[2],
            dados[3], dados[4], dados[5], Integer.parseInt(dados[6])
        );
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | Status: " + status +
               " | Início: " + dataInicio + " | Término: " + dataTerminoPrevista;
    }
}
