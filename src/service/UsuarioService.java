
package src.service;

import src.model.Usuario;
import java.util.ArrayList;

public class UsuarioService {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private int proximoId = 1;

    public UsuarioService() {
        // Usuario administrador inicial para acessar o sistema
        Usuario admin = new Usuario(
            proximoId++,
            "Administrador",
            "admin@baseforte.com",
            "123456",
            "ADMINISTRADOR",
            "TI"
        );

        usuarios.add(admin);
    }

    public boolean cadastrarUsuario(String nome, String email,
                                    String senha, String perfil,
                                    String setor) {

        if (nome.isBlank() || email.isBlank() || senha.isBlank()
                || perfil.isBlank() || setor.isBlank()) {
            System.out.println("Preencha todos os campos.");
            return false;
        }

        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Esse email ja esta cadastrado.");
                return false;
            }
        }

        Usuario usuario = new Usuario(
            proximoId++, nome, email, senha, perfil, setor
        );

        usuarios.add(usuario);

        System.out.println("Usuario cadastrado com sucesso!");
        return true;
    }

    public Usuario fazerLogin(String email, String senha) {

        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)
                    && u.getSenha().equals(senha)) {
                return u;
            }
        }

        return null;
    }

    public void listarUsuarios() {

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
            return;
        }

        for (Usuario u : usuarios) {
            System.out.println("-------------------------");
            System.out.println("ID: " + u.getId());
            System.out.println("Nome: " + u.getNome());
            System.out.println("Email: " + u.getEmail());
            System.out.println("Setor: " + u.getSetor());
            System.out.println("Perfil: " + u.getPerfil());
        }
    }

    public boolean existeEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}
