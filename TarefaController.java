package controller;

import model.Tarefa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsável pelo gerenciamento de Tarefas.
 * Permite cadastrar, listar, atualizar e persistir tarefas por projeto.
 */
public class TarefaController {

    private static final String ARQUIVO = "dados/tarefas.txt";
    private List<Tarefa> tarefas;
    private int proximoId;

    public TarefaController() {
        tarefas = new ArrayList<>();
        proximoId = 1;
        carregarDoArquivo();
    }

    // Cadastra uma nova tarefa
    public boolean cadastrar(String titulo, String descricao, String dataInicio,
                              String dataTermino, int idProjeto, int idResponsavel) {
        Tarefa nova = new Tarefa(proximoId++, titulo, descricao, dataInicio,
                                  dataTermino, Tarefa.PENDENTE, idProjeto, idResponsavel);
        tarefas.add(nova);
        salvarNoArquivo();
        System.out.println("Tarefa cadastrada com sucesso!");
        return true;
    }

    // Lista todas as tarefas de um projeto específico
    public List<Tarefa> listarPorProjeto(int idProjeto) {
        List<Tarefa> resultado = new ArrayList<>();
        for (Tarefa t : tarefas) {
            if (t.getIdProjeto() == idProjeto) resultado.add(t);
        }
        return resultado;
    }

    // Exibe tarefas de um projeto no console
    public void listarPorProjetoConsole(int idProjeto) {
        List<Tarefa> lista = listarPorProjeto(idProjeto);
        if (lista.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada para este projeto.");
            return;
        }
        System.out.println("\n--- TAREFAS DO PROJETO ID " + idProjeto + " ---");
        for (Tarefa t : lista) {
            System.out.println(t);
        }
    }

    // Atualiza o status de uma tarefa
    public boolean atualizarStatus(int id, String novoStatus) {
        Tarefa t = buscarPorId(id);
        if (t == null) { System.out.println("Tarefa não encontrada."); return false; }
        t.setStatus(novoStatus);
        salvarNoArquivo();
        System.out.println("Status da tarefa atualizado para: " + novoStatus);
        return true;
    }

    // Busca tarefa por ID
    public Tarefa buscarPorId(int id) {
        for (Tarefa t : tarefas) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    public List<Tarefa> getTodos() { return tarefas; }

    private void salvarNoArquivo() {
        try {
            new File("dados").mkdirs();
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));
            for (Tarefa t : tarefas) {
                bw.write(t.toFileString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar tarefas: " + e.getMessage());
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
                    Tarefa t = Tarefa.fromFileString(linha);
                    tarefas.add(t);
                    if (t.getId() >= proximoId) proximoId = t.getId() + 1;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao carregar tarefas: " + e.getMessage());
        }
    }
}
