
package src;

import java.util.Scanner;

import src.model.Usuario;
import src.service.UsuarioService;
import src.service.ChamadoService;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static UsuarioService usuarioService = new UsuarioService();
    static ChamadoService chamadoService = new ChamadoService();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n===== SISTEMA BASE FORTE =====");
            System.out.println("1 - Fazer login");
            System.out.println("0 - Sair");

            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {

                case 1:
                    fazerLogin();
                    break;

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // LOGIN
    public static void fazerLogin() {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuario = usuarioService.fazerLogin(email, senha);

        if (usuario == null) {
            System.out.println("Email ou senha incorretos.");
            return;
        }

        System.out.println("\nBem-vindo, " + usuario.getNome() + "!");

        if (usuario.getPerfil().equalsIgnoreCase("ADMINISTRADOR")) {
            menuAdministrador(usuario);
        } else {
            menuUsuario(usuario);
        }
    }

    // MENU DO ADMINISTRADOR
    public static void menuAdministrador(Usuario usuario) {

        int opcao;

        do {
            System.out.println("\n===== MENU ADMINISTRADOR =====");
            System.out.println("1 - Abrir chamado");
            System.out.println("2 - Listar chamados");
            System.out.println("3 - Consultar chamado");
            System.out.println("4 - Encerrar chamado");
            System.out.println("5 - Cancelar chamado");
            System.out.println("6 - Cadastrar usuario");
            System.out.println("7 - Listar usuarios");
            System.out.println("0 - Sair da conta");

            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {

                case 1:
                    abrirChamado(usuario);
                    break;

                case 2:
                    chamadoService.listarChamados();
                    break;

                case 3:
                    consultarChamado(usuario, true);
                    break;

                case 4:
                    int idEncerrar = lerInteiro("ID do chamado: ");
                    chamadoService.encerrarChamado(idEncerrar);
                    break;

                case 5:
                    cancelarChamado(usuario, true);
                    break;

                case 6:
                    cadastrarUsuario();
                    break;

                case 7:
                    usuarioService.listarUsuarios();
                    break;

                case 0:
                    System.out.println("Saindo da conta...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // MENU DO USUARIO
    public static void menuUsuario(Usuario usuario) {

        int opcao;

        do {
            System.out.println("\n===== MENU DO USUARIO =====");
            System.out.println("1 - Abrir chamado");
            System.out.println("2 - Meus chamados");
            System.out.println("3 - Consultar chamado");
            System.out.println("4 - Cancelar chamado");
            System.out.println("0 - Sair da conta");

            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {

                case 1:
                    abrirChamado(usuario);
                    break;

                case 2:
                    chamadoService.listarChamadosUsuario(
                        usuario.getEmail()
                    );
                    break;

                case 3:
                    consultarChamado(usuario, false);
                    break;

                case 4:
                    cancelarChamado(usuario, false);
                    break;

                case 0:
                    System.out.println("Saindo da conta...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // ABRIR CHAMADO
    public static void abrirChamado(Usuario usuario) {

        System.out.println("\n===== ABERTURA DE CHAMADO =====");

        System.out.print("Setor: ");
        String setor = scanner.nextLine();

        System.out.print("Descricao do problema: ");
        String descricao = scanner.nextLine();

        System.out.println("\nPrioridade:");
        System.out.println("1 - Baixa");
        System.out.println("2 - Media");
        System.out.println("3 - Alta");
        System.out.println("4 - Urgente");

        int escolha = lerInteiro("Escolha: ");

        String prioridade;

        switch (escolha) {

            case 1:
                prioridade = "Baixa";
                break;

            case 2:
                prioridade = "Media";
                break;

            case 3:
                prioridade = "Alta";
                break;

            case 4:
                prioridade = "Urgente";
                break;

            default:
                System.out.println("Prioridade invalida.");
                return;
        }

        limparTerminal();

        chamadoService.cadastrarChamado(
            setor,
            descricao,
            prioridade,
            usuario.getEmail()
        );
    }

    // CONSULTAR CHAMADO
    public static void consultarChamado(
            Usuario usuario,
            boolean administrador) {

        int id = lerInteiro("Informe o ID do chamado: ");

        chamadoService.consultarChamado(
            id,
            usuario.getEmail(),
            administrador
        );
    }

    // CANCELAR CHAMADO
    public static void cancelarChamado(
            Usuario usuario,
            boolean administrador) {

        int id = lerInteiro("Informe o ID do chamado: ");

        System.out.print("Motivo do cancelamento: ");
        String motivo = scanner.nextLine();

        chamadoService.cancelarChamado(
            id,
            motivo,
            usuario.getEmail(),
            administrador
        );
    }

    // CADASTRAR USUARIO
    public static void cadastrarUsuario() {

        System.out.println("\n===== CADASTRO DE USUARIO =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.println("Perfil:");
        System.out.println("1 - ADMINISTRADOR");
        System.out.println("2 - USUARIO");

        int escolha = lerInteiro("Escolha: ");

        String perfil;

        if (escolha == 1) {
            perfil = "ADMINISTRADOR";

        } else if (escolha == 2) {
            perfil = "USUARIO";

        } else {
            System.out.println("Perfil invalido.");
            return;
        }

        System.out.print("Setor: ");
        String setor = scanner.nextLine();

        usuarioService.cadastrarUsuario(
            nome,
            email,
            senha,
            perfil,
            setor
        );
    }

    // LER NUMEROS COM VALIDACAO
    public static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    // LIMPAR TERMINAL 
    public static void limparTerminal() {

        try {
            new ProcessBuilder("cmd", "/c", "cls")
                .inheritIO()
                .start()
                .waitFor();

        } catch (Exception e) {
            System.out.println("Erro ao limpar o terminal.");
        }
    }
}
