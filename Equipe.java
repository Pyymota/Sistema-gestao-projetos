package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa uma Equipe no sistema.
 * Uma equipe pode ter vários membros (usuários) e atuar em vários projetos.
 */
public class Equipe {

    // Atributos
    private int id;
    private String nome;
    private String descricao;
    private List<Integer> idsMembros; // IDs dos usuários membros da equipe

    // Construtor
    public Equipe(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.idsMembros = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Integer> getIdsMembros() { return idsMembros; }

    // Adiciona um membro à equipe
    public void adicionarMembro(int idUsuario) {
        if (!idsMembros.contains(idUsuario)) {
            idsMembros.add(idUsuario);
        }
    }

    // Remove um membro da equipe
    public void removerMembro(int idUsuario) {
        idsMembros.remove(Integer.valueOf(idUsuario));
    }

    // Representação em texto para salvar em arquivo
    public String toFileString() {
        StringBuilder membros = new StringBuilder();
        for (int i = 0; i < idsMembros.size(); i++) {
            membros.append(idsMembros.get(i));
            if (i < idsMembros.size() - 1) membros.append(",");
        }
        return id + ";" + nome + ";" + descricao + ";" + membros.toString();
    }

    // Recria uma Equipe a partir de uma linha do arquivo
    public static Equipe fromFileString(String linha) {
        String[] dados = linha.split(";");
        Equipe equipe = new Equipe(Integer.parseInt(dados[0]), dados[1], dados[2]);
        if (dados.length > 3 && !dados[3].isEmpty()) {
            for (String idStr : dados[3].split(",")) {
                equipe.adicionarMembro(Integer.parseInt(idStr));
            }
        }
        return equipe;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | Membros: " + idsMembros.size();
    }
}
