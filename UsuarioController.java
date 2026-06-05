package controller;

import model.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento de Usuários.
 * Realiza operações de cadastro, listagem, busca e persistência em arquivo.
 */
public class UsuarioController {

    private static final String ARQUIVO = "dados/usuarios.txt";
    private List<Usuario> usuarios;
    private int proximoId;

    // Construtor: carrega os dados do arquivo ao iniciar
    public UsuarioController() {
        usuarios = new ArrayList<>();
        proximoId = 1;
        carregarDoArquivo();
    }

    // Cadastra um novo usuário
    public boolean cadastrar(String nome, String cpf, String email, String cargo,
                              String login, String senha, String perfil) {
        // Verifica se login já existe
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) {
                System.out.println("Erro: login já cadastrado.");
                return false;
            }
        }
        Usuario novo = new Usuario(proximoId++, nome, cpf, email, cargo, login, senha, perfil);
        usuarios.add(novo);
        salvarNoArquivo();
        System.out.println("Usuário cadastrado com sucesso!");
        return true;
    }

    // Lista todos os usuários
    public void listarTodos() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    // Busca usuário por ID
    public Usuario buscarPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    // Busca usuário por login
    public Usuario buscarPorLogin(String login) {
        for (Usuario u : usuarios) {
            if (u.getLogin().equalsIgnoreCase(login)) return u;
        }
        return null;
    }

    // Retorna lista completa
    public List<Usuario> getTodos() {
        return usuarios;
    }

    // Remove usuário por ID
    public boolean remover(int id) {
        Usuario u = buscarPorId(id);
        if (u == null) {
            System.out.println("Usuário não encontrado.");
            return false;
        }
        usuarios.remove(u);
        salvarNoArquivo();
        System.out.println("Usuário removido com sucesso.");
        return true;
    }

    // Salva todos os usuários no arquivo
    private void salvarNoArquivo() {
        try {
            new File("dados").mkdirs();
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));
            for (Usuario u : usuarios) {
                bw.write(u.toFileString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    // Carrega usuários do arquivo
    private void carregarDoArquivo() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return;
        try {
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    Usuario u = Usuario.fromFileString(linha);
                    usuarios.add(u);
                    if (u.getId() >= proximoId) proximoId = u.getId() + 1;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao carregar usuários: " + e.getMessage());
        }
    }
}
