package view;

import controller.*;
import model.*;
import java.util.Scanner;

/**
 * Classe principal de interface com o usuário.
 * Responsável por exibir menus e capturar entradas do usuário (camada View no MVC).
 */
public class Menu {

    private Scanner scanner;
    private UsuarioController usuarioCtrl;
    private ProjetoController projetoCtrl;
    private EquipeController equipeCtrl;
    private TarefaController tarefaCtrl;

    public Menu() {
        scanner = new Scanner(System.in);
        usuarioCtrl = new UsuarioController();
        projetoCtrl = new ProjetoController();
        equipeCtrl  = new EquipeController();
        tarefaCtrl  = new TarefaController();
    }

    // Inicia o sistema
    public void iniciar() {
        System.out.println("============================================");
        System.out.println("  SISTEMA DE GESTÃO DE PROJETOS E EQUIPES  ");
        System.out.println("============================================");

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> menuUsuarios();
                case 2 -> menuProjetos();
                case 3 -> menuEquipes();
                case 4 -> menuTarefas();
                case 5 -> menuRelatorios();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n========== MENU PRINCIPAL ==========");
        System.out.println("1 - Gerenciar Usuários");
        System.out.println("2 - Gerenciar Projetos");
        System.out.println("3 - Gerenciar Equipes");
        System.out.println("4 - Gerenciar Tarefas");
        System.out.println("5 - Relatórios");
        System.out.println("0 - Sair");
        System.out.println("=====================================");
    }

    // ===================== MENU USUÁRIOS =====================
    private void menuUsuarios() {
        int opcao;
        do {
            System.out.println("\n--- USUÁRIOS ---");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Remover usuário");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarUsuario();
                case 2 -> usuarioCtrl.listarTodos();
                case 3 -> removerUsuario();
                case 0 -> {}
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarUsuario() {
        System.out.println("\n-- Cadastrar Usuário --");
        String nome   = lerTexto("Nome completo: ");
        String cpf    = lerTexto("CPF: ");
        String email  = lerTexto("E-mail: ");
        String cargo  = lerTexto("Cargo: ");
        String login  = lerTexto("Login: ");
        String senha  = lerTexto("Senha: ");
        System.out.println("Perfis disponíveis: ADMINISTRADOR | GERENTE | COLABORADOR");
        String perfil = lerTexto("Perfil: ").toUpperCase();
        usuarioCtrl.cadastrar(nome, cpf, email, cargo, login, senha, perfil);
    }

    private void removerUsuario() {
        usuarioCtrl.listarTodos();
        int id = lerInt("ID do usuário a remover: ");
        usuarioCtrl.remover(id);
    }

    // ===================== MENU PROJETOS =====================
    private void menuProjetos() {
        int opcao;
        do {
            System.out.println("\n--- PROJETOS ---");
            System.out.println("1 - Cadastrar projeto");
            System.out.println("2 - Listar projetos");
            System.out.println("3 - Atualizar status do projeto");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarProjeto();
                case 2 -> projetoCtrl.listarTodos();
                case 3 -> atualizarStatusProjeto();
                case 0 -> {}
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarProjeto() {
        System.out.println("\n-- Cadastrar Projeto --");
        String nome      = lerTexto("Nome do projeto: ");
        String descricao = lerTexto("Descrição: ");
        String dataIni   = lerTexto("Data de início (dd/mm/aaaa): ");
        String dataFim   = lerTexto("Data de término prevista (dd/mm/aaaa): ");
        usuarioCtrl.listarTodos();
        int idGerente    = lerInt("ID do gerente responsável: ");
        projetoCtrl.cadastrar(nome, descricao, dataIni, dataFim, idGerente);
    }

    private void atualizarStatusProjeto() {
        projetoCtrl.listarTodos();
        int id = lerInt("ID do projeto: ");
        System.out.println("Status: PLANEJADO | EM_ANDAMENTO | CONCLUIDO | CANCELADO");
        String status = lerTexto("Novo status: ").toUpperCase();
        projetoCtrl.atualizarStatus(id, status);
    }

    // ===================== MENU EQUIPES =====================
    private void menuEquipes() {
        int opcao;
        do {
            System.out.println("\n--- EQUIPES ---");
            System.out.println("1 - Cadastrar equipe");
            System.out.println("2 - Listar equipes");
            System.out.println("3 - Adicionar membro à equipe");
            System.out.println("4 - Remover membro da equipe");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarEquipe();
                case 2 -> equipeCtrl.listarTodos(usuarioCtrl);
                case 3 -> adicionarMembroEquipe();
                case 4 -> removerMembroEquipe();
                case 0 -> {}
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarEquipe() {
        System.out.println("\n-- Cadastrar Equipe --");
        String nome      = lerTexto("Nome da equipe: ");
        String descricao = lerTexto("Descrição: ");
        equipeCtrl.cadastrar(nome, descricao);
    }

    private void adicionarMembroEquipe() {
        equipeCtrl.listarTodos(usuarioCtrl);
        int idEquipe = lerInt("ID da equipe: ");
        usuarioCtrl.listarTodos();
        int idUsuario = lerInt("ID do usuário a adicionar: ");
        equipeCtrl.adicionarMembro(idEquipe, idUsuario, usuarioCtrl);
    }

    private void removerMembroEquipe() {
        equipeCtrl.listarTodos(usuarioCtrl);
        int idEquipe  = lerInt("ID da equipe: ");
        int idUsuario = lerInt("ID do usuário a remover: ");
        equipeCtrl.removerMembro(idEquipe, idUsuario);
    }

    // ===================== MENU TAREFAS =====================
    private void menuTarefas() {
        int opcao;
        do {
            System.out.println("\n--- TAREFAS ---");
            System.out.println("1 - Cadastrar tarefa");
            System.out.println("2 - Listar tarefas de um projeto");
            System.out.println("3 - Atualizar status da tarefa");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarTarefa();
                case 2 -> listarTarefasProjeto();
                case 3 -> atualizarStatusTarefa();
                case 0 -> {}
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarTarefa() {
        System.out.println("\n-- Cadastrar Tarefa --");
        String titulo    = lerTexto("Título da tarefa: ");
        String descricao = lerTexto("Descrição: ");
        String dataIni   = lerTexto("Data de início (dd/mm/aaaa): ");
        String dataFim   = lerTexto("Data de término (dd/mm/aaaa): ");
        projetoCtrl.listarTodos();
        int idProjeto    = lerInt("ID do projeto: ");
        usuarioCtrl.listarTodos();
        int idResponsavel = lerInt("ID do responsável: ");
        tarefaCtrl.cadastrar(titulo, descricao, dataIni, dataFim, idProjeto, idResponsavel);
    }

    private void listarTarefasProjeto() {
        projetoCtrl.listarTodos();
        int idProjeto = lerInt("ID do projeto: ");
        tarefaCtrl.listarPorProjetoConsole(idProjeto);
    }

    private void atualizarStatusTarefa() {
        int idProjeto = lerInt("ID do projeto: ");
        tarefaCtrl.listarPorProjetoConsole(idProjeto);
        int id = lerInt("ID da tarefa: ");
        System.out.println("Status: PENDENTE | EM_ANDAMENTO | CONCLUIDA");
        String status = lerTexto("Novo status: ").toUpperCase();
        tarefaCtrl.atualizarStatus(id, status);
    }

    // ===================== RELATÓRIOS =====================
    private void menuRelatorios() {
        System.out.println("\n--- RELATÓRIOS ---");
        projetoCtrl.listarTodos();
        int idProjeto = lerInt("ID do projeto para gerar relatório: ");
        projetoCtrl.gerarRelatorio(idProjeto, tarefaCtrl);
    }

    // ===================== UTILITÁRIOS =====================
    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }
}
