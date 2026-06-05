package model;

/**
 * Classe que representa uma Tarefa vinculada a um Projeto.
 * Cada tarefa é atribuída a um colaborador e possui um status de andamento.
 */
public class Tarefa {

    // Status possíveis de uma tarefa
    public static final String PENDENTE     = "PENDENTE";
    public static final String EM_ANDAMENTO = "EM_ANDAMENTO";
    public static final String CONCLUIDA    = "CONCLUIDA";

    // Atributos
    private int id;
    private String titulo;
    private String descricao;
    private String dataInicio;
    private String dataTermino;
    private String status;
    private int idProjeto;      // Projeto ao qual a tarefa pertence
    private int idResponsavel;  // Usuário responsável pela tarefa

    // Construtor
    public Tarefa(int id, String titulo, String descricao, String dataInicio,
                  String dataTermino, String status, int idProjeto, int idResponsavel) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTermino = dataTermino;
        this.status = status;
        this.idProjeto = idProjeto;
        this.idResponsavel = idResponsavel;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDataInicio() { return dataInicio; }
    public void setDataInicio(String dataInicio) { this.dataInicio = dataInicio; }

    public String getDataTermino() { return dataTermino; }
    public void setDataTermino(String dataTermino) { this.dataTermino = dataTermino; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getIdProjeto() { return idProjeto; }
    public void setIdProjeto(int idProjeto) { this.idProjeto = idProjeto; }

    public int getIdResponsavel() { return idResponsavel; }
    public void setIdResponsavel(int idResponsavel) { this.idResponsavel = idResponsavel; }

    // Representação em texto para salvar em arquivo
    public String toFileString() {
        return id + ";" + titulo + ";" + descricao + ";" + dataInicio + ";" +
               dataTermino + ";" + status + ";" + idProjeto + ";" + idResponsavel;
    }

    // Recria uma Tarefa a partir de uma linha do arquivo
    public static Tarefa fromFileString(String linha) {
        String[] dados = linha.split(";");
        return new Tarefa(
            Integer.parseInt(dados[0]), dados[1], dados[2],
            dados[3], dados[4], dados[5],
            Integer.parseInt(dados[6]), Integer.parseInt(dados[7])
        );
    }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " | Status: " + status +
               " | Projeto ID: " + idProjeto + " | Responsável ID: " + idResponsavel;
    }
}
