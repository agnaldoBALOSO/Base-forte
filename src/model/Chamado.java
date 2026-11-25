
package src.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Chamado {

    private int id;
    private String setor;
    private String descricao;
    private String prioridade;
    private String status;
    private LocalDate dataAbertura;
    private LocalDate dataLimite;
    private LocalDate dataEncerramento;
    private String solicitanteEmail;
    private String motivoCancelamento;

    private ArrayList<String> historico = new ArrayList<>();

    public Chamado(int id, String setor, String descricao,
                   String prioridade, String solicitanteEmail) {

        this.id = id;
        this.setor = setor;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = "Aberto";
        this.dataAbertura = LocalDate.now();
        this.dataLimite = LocalDate.now().plusDays(3);
        this.dataEncerramento = null;
        this.solicitanteEmail = solicitanteEmail;
        this.motivoCancelamento = "";

        registrarHistorico("Chamado aberto em " + dataAbertura);
    }

    public int getId() {
        return id;
    }

    public String getSetor() {
        return setor;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public LocalDate getDataLimite() {
        return dataLimite;
    }

    public LocalDate getDataEncerramento() {
        return dataEncerramento;
    }

    public String getSolicitanteEmail() {
        return solicitanteEmail;
    }

    public String getMotivoCancelamento() {
        return motivoCancelamento;
    }

    public ArrayList<String> getHistorico() {
        return historico;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDataEncerramento(LocalDate dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }

    public void setMotivoCancelamento(String motivoCancelamento) {
        this.motivoCancelamento = motivoCancelamento;
    }

    public void registrarHistorico(String registro) {
        historico.add(registro);
    }
}
