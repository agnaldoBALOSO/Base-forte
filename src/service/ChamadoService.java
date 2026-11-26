
package src.service;

import src.model.Chamado;
import java.util.ArrayList;
import java.time.LocalDate;

public class ChamadoService {

    private ArrayList<Chamado> chamados = new ArrayList<>();
    private int proximoId = 1;

    // ABRIR CHAMADO
    public void cadastrarChamado(String setor, String descricao,
                                 String prioridade, String email) {

        if (setor.isBlank() || descricao.isBlank()) {
            System.out.println("Preencha todos os campos.");
            return;
        }

        Chamado chamado = new Chamado(
            proximoId++, setor, descricao, prioridade, email
        );

        chamados.add(chamado);
        
        System.out.println("Chamado cadastrado com sucesso!");
        System.out.println("Numero do chamado: " + chamado.getId());
    }

    // LISTAR TODOS OS CHAMADOS
    public void listarChamados() {

        if (chamados.isEmpty()) {
            System.out.println("Nenhum chamado cadastrado.");
            return;
        }

        for (Chamado c : chamados) {
            exibirChamado(c);
        }
    }

    // LISTAR CHAMADOS DE UM USUARIO
    public void listarChamadosUsuario(String email) {

        boolean encontrou = false;

        for (Chamado c : chamados) {
            if (c.getSolicitanteEmail().equalsIgnoreCase(email)) {
                exibirChamado(c);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Voce nao possui chamados cadastrados.");
        }
    }

    // EXIBIR INFORMACOES
    private void exibirChamado(Chamado c) {

        System.out.println("\n-------------------------");
        System.out.println("Numero: " + c.getId());
        System.out.println("Solicitante: " + c.getSolicitanteEmail());
        System.out.println("Setor: " + c.getSetor());
        System.out.println("Descricao: " + c.getDescricao());
        System.out.println("Prioridade: " + c.getPrioridade());
        System.out.println("Status: " + c.getStatus());
        System.out.println("Abertura: " + c.getDataAbertura());
        System.out.println("Prazo: " + c.getDataLimite());

        if (c.getStatus().equals("Cancelado")) {
            System.out.println("Motivo: " + c.getMotivoCancelamento());
        }
    }

    // BUSCAR CHAMADO PELO ID
    private Chamado buscarPorId(int id) {

        for (Chamado c : chamados) {
            if (c.getId() == id) {
                return c;
            }
        }

        return null;
    }

    // CONSULTAR CHAMADO
    public void consultarChamado(int id, String email, boolean administrador) {

        Chamado c = buscarPorId(id);

        if (c == null) {
            System.out.println("Chamado nao encontrado.");
            return;
        }

        if (!administrador &&
                !c.getSolicitanteEmail().equalsIgnoreCase(email)) {
            System.out.println("Voce nao tem permissao para consultar este chamado.");
            return;
        }

        exibirChamado(c);
    }

    // ENCERRAR CHAMADO
    public void encerrarChamado(int id) {

        Chamado c = buscarPorId(id);

        if (c == null) {
            System.out.println("Chamado nao encontrado.");
            return;
        }

        if (!c.getStatus().equals("Aberto")) {
            System.out.println("Esse chamado nao esta aberto.");
            return;
        }

        c.setStatus("Encerrado");
        c.setDataEncerramento(LocalDate.now());

        c.registrarHistorico(
            "Chamado encerrado em " + LocalDate.now()
        );

        System.out.println("Chamado encerrado com sucesso!");
    }

    // CANCELAR CHAMADO
    public void cancelarChamado(int id, String motivo,
                                String email, boolean administrador) {

        Chamado c = buscarPorId(id);

        if (c == null) {
            System.out.println("Chamado nao encontrado.");
            return;
        }

        if (!administrador &&
                !c.getSolicitanteEmail().equalsIgnoreCase(email)) {
            System.out.println("Voce nao tem permissao para cancelar este chamado.");
            return;
        }

        if (!c.getStatus().equals("Aberto")) {
            System.out.println("Somente chamados abertos podem ser cancelados.");
            return;
        }

        if (motivo.isBlank()) {
            System.out.println("Informe o motivo do cancelamento.");
            return;
        }

        c.setStatus("Cancelado");
        c.setMotivoCancelamento(motivo);

        c.registrarHistorico(
            "Chamado cancelado em " + LocalDate.now()
            + ". Motivo: " + motivo
        );

        System.out.println("Chamado cancelado com sucesso!");
    }

    // REABRIR CHAMADO EM ATE 3 DIAS
    public void reabrirChamado(int id, String email, boolean administrador) {

        Chamado c = buscarPorId(id);

        if (c == null) {
            System.out.println("Chamado nao encontrado.");
            return;
        }

        if (!administrador &&
                !c.getSolicitanteEmail().equalsIgnoreCase(email)) {
            System.out.println("Voce nao tem permissao para reabrir este chamado.");
            return;
        }

        if (!c.getStatus().equals("Encerrado")) {
            System.out.println("Somente chamados encerrados podem ser reabertos.");
            return;
        }

        LocalDate limiteReabertura = c.getDataEncerramento().plusDays(3);

        if (LocalDate.now().isAfter(limiteReabertura)) {
            System.out.println("O prazo de 3 dias para reabertura terminou.");
            return;
        }

        c.setStatus("Aberto");
        c.setDataEncerramento(null);

        c.registrarHistorico(
            "Chamado reaberto em " + LocalDate.now()
        );

        System.out.println("Chamado reaberto com sucesso!");
    }

    // VISUALIZAR HISTORICO
    public void visualizarHistorico(int id, String email,
                                    boolean administrador) {

        Chamado c = buscarPorId(id);

        if (c == null) {
            System.out.println("Chamado nao encontrado.");
            return;
        }

        if (!administrador &&
                !c.getSolicitanteEmail().equalsIgnoreCase(email)) {
            System.out.println("Voce nao tem permissao para ver este historico.");
            return;
        }

        System.out.println("\n===== HISTORICO DO CHAMADO " + id + " =====");

        for (String registro : c.getHistorico()) {
            System.out.println(registro);
        }
    }

    // RELATORIO GERAL
    public void gerarRelatorio() {

        int abertos = 0;
        int encerrados = 0;
        int cancelados = 0;

        for (Chamado c : chamados) {

            if (c.getStatus().equals("Aberto")) {
                abertos++;
            } else if (c.getStatus().equals("Encerrado")) {
                encerrados++;
            } else if (c.getStatus().equals("Cancelado")) {
                cancelados++;
            }
        }

        System.out.println("\n===== RELATORIO DE CHAMADOS =====");
        System.out.println("Total: " + chamados.size());
        System.out.println("Abertos: " + abertos);
        System.out.println("Encerrados: " + encerrados);
        System.out.println("Cancelados: " + cancelados);
    }

    // ALERTA DE PRAZO
    public void verificarPrazos() {

        System.out.println("\n===== ALERTAS DE PRAZO =====");

        boolean encontrou = false;

        for (Chamado c : chamados) {

            if (c.getStatus().equals("Aberto")) {

                encontrou = true;

                if (LocalDate.now().isAfter(c.getDataLimite())) {
                    System.out.println(
                        "ATRASADO - Chamado " + c.getId()
                    );
                } else if (!LocalDate.now().isBefore(
                        c.getDataLimite().minusDays(1))) {
                    System.out.println(
                        "ATENCAO - Prazo proximo: chamado " + c.getId()
                    );
                }
            }
        }

        if (!encontrou) {
            System.out.println("Nao existem chamados abertos.");
        }
    }
}
