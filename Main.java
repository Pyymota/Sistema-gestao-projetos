import view.Menu;

/**
 * Classe principal do Sistema de Gestão de Projetos e Equipes.
 * Desenvolvido para clientes Oracle que necessitam de controle efetivo
 * sobre projetos, tarefas e equipes de desenvolvimento.
 *
 * Arquitetura: MVC (Model-View-Controller)
 * Linguagem  : Java
 * Persistência: Arquivos de texto (.txt)
 *
 * @author Pyetra Mota
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.iniciar();
    }
}
