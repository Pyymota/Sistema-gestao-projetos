package controller;

import model.Projeto;
import model.Tarefa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento de Projetos.
 * Realiza operações de cadastro, listagem, atualização de status e persistência.
 */
public class ProjetoController {

    private static final String ARQUIVO = "dados/projetos.txt";
    private List<Projeto> projetos;
    private int proximoId;

    public ProjetoController() {
        projetos = new ArrayList<>();
        proximoId = 1;
        carregarDoArquivo();
    }

    // Cadastra um novo projeto
    public boolean cadastrar(String nome, String descricao, String dataInicio,
                              String dataTermino, int idGerente) {
        Projeto novo = new Projeto(proximoId++, nome, descricao, dataInicio,
                                   dataTermino, Projeto.PLANEJADO, idGerente);
        projetos.add(novo);
        salvarNoArquivo();
        System.out.println("Projeto cadastrado com sucesso!");
        return true;
    }

    // Lista todos os projetos
    public void listarTodos() {
        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.");
            return;
        }
        System.out.println("\n--- LISTA DE PROJETOS ---");
        for (Projeto p : projetos) {
            System.out.println(p);
        }
    }

    // Busca projeto por ID
    public Projeto buscarPorId(int id) {
        for (Projeto p : projetos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // Atualiza o status de um projeto
    public boolean atualizarStatus(int id, String novoStatus) {
        Projeto p = buscarPorId(id);
        if (p == null) {
            System.out.println("Projeto não encontrado.");
            return false;
        }
        p.setStatus(novoStatus);
        salvarNoArquivo();
        System.out.println("Status atualizado para: " + novoStatus);
        return true;
    }

    // Gera relatório de desempenho de um projeto
    public void gerarRelatorio(int idProjeto, TarefaController tarefaController) {
        Projeto p = buscarPorId(idProjeto);
        if (p == null) {
            System.out.println("Projeto não encontrado.");
            return;
        }

        List<Tarefa> tarefas = tarefaController.listarPorProjeto(idProjeto);
        int total = tarefas.size();
        int concluidas = 0;
        int emAndamento = 0;
        int pendentes = 0;

        for (Tarefa t : tarefas) {
            if (t.getStatus().equals(Tarefa.CONCLUIDA))    concluidas++;
            else if (t.getStatus().equals(Tarefa.EM_ANDAMENTO)) emAndamento++;
            else pendentes++;
        }

        System.out.println("\n========== RELATÓRIO DO PROJETO ==========");
        System.out.println("Projeto  : " + p.getNome());
        System.out.println("Status   : " + p.getStatus());
        System.out.println("Início   : " + p.getDataInicio());
        System.out.println("Término  : " + p.getDataTerminoPrevista());
        System.out.println("------------------------------------------");
        System.out.println("Total de tarefas  : " + total);
        System.out.println("Concluídas        : " + concluidas);
        System.out.println("Em andamento      : " + emAndamento);
        System.out.println("Pendentes         : " + pendentes);
        if (total > 0) {
            int percentual = (concluidas * 100) / total;
            System.out.println("Progresso         : " + percentual + "%");
        }
        System.out.println("==========================================");
    }

    public List<Projeto> getTodos() { return projetos; }

    private void salvarNoArquivo() {
        try {
            new File("dados").mkdirs();
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));
            for (Projeto p : projetos) {
                bw.write(p.toFileString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar projetos: " + e.getMessage());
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
                    Projeto p = Projeto.fromFileString(linha);
                    projetos.add(p);
                    if (p.getId() >= proximoId) proximoId = p.getId() + 1;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao carregar projetos: " + e.getMessage());
        }
    }
}
