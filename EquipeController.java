package controller;

import model.Equipe;
import model.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento de Equipes.
 * Permite cadastrar equipes, adicionar membros e vincular a projetos.
 */
public class EquipeController {

    private static final String ARQUIVO = "dados/equipes.txt";
    private List<Equipe> equipes;
    private int proximoId;

    public EquipeController() {
        equipes = new ArrayList<>();
        proximoId = 1;
        carregarDoArquivo();
    }

    // Cadastra uma nova equipe
    public boolean cadastrar(String nome, String descricao) {
        Equipe nova = new Equipe(proximoId++, nome, descricao);
        equipes.add(nova);
        salvarNoArquivo();
        System.out.println("Equipe cadastrada com sucesso!");
        return true;
    }

    // Adiciona um membro à equipe
    public boolean adicionarMembro(int idEquipe, int idUsuario, UsuarioController usuarioCtrl) {
        Equipe e = buscarPorId(idEquipe);
        if (e == null) { System.out.println("Equipe não encontrada."); return false; }

        Usuario u = usuarioCtrl.buscarPorId(idUsuario);
        if (u == null) { System.out.println("Usuário não encontrado."); return false; }

        e.adicionarMembro(idUsuario);
        salvarNoArquivo();
        System.out.println(u.getNomeCompleto() + " adicionado à equipe " + e.getNome());
        return true;
    }

    // Remove um membro da equipe
    public boolean removerMembro(int idEquipe, int idUsuario) {
        Equipe e = buscarPorId(idEquipe);
        if (e == null) { System.out.println("Equipe não encontrada."); return false; }
        e.removerMembro(idUsuario);
        salvarNoArquivo();
        System.out.println("Membro removido da equipe.");
        return true;
    }

    // Lista todas as equipes
    public void listarTodos(UsuarioController usuarioCtrl) {
        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
            return;
        }
        System.out.println("\n--- LISTA DE EQUIPES ---");
        for (Equipe e : equipes) {
            System.out.println(e);
            System.out.print("   Membros: ");
            if (e.getIdsMembros().isEmpty()) {
                System.out.println("(nenhum)");
            } else {
                for (int idMembro : e.getIdsMembros()) {
                    Usuario u = usuarioCtrl.buscarPorId(idMembro);
                    System.out.print(u != null ? u.getNomeCompleto() + "  " : "ID:" + idMembro + "  ");
                }
                System.out.println();
            }
        }
    }

    // Busca equipe por ID
    public Equipe buscarPorId(int id) {
        for (Equipe e : equipes) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public List<Equipe> getTodos() { return equipes; }

    private void salvarNoArquivo() {
        try {
            new File("dados").mkdirs();
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));
            for (Equipe e : equipes) {
                bw.write(e.toFileString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar equipes: " + e.getMessage());
        }
    }

    private void carregarDoArquivo() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return;
        try {
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    Equipe e = Equipe.fromFileString(linha);
                    equipes.add(e);
                    if (e.getId() >= proximoId) proximoId = e.getId() + 1;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao carregar equipes: " + e.getMessage());
        }
    }
}
