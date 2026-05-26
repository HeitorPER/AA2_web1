package br.ufscar.dc.dsw.AA2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Relatorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "inscricao_id", unique = true)
    private Inscricao inscricao;

    private String conteudo;
    private String dataEnvio;
    private String statusSupervisor = "PENDENTE";
    private String statusResponsavel = "PENDENTE";
    private String obsResponsavel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Inscricao getInscricao() {
        return inscricao;
    }

    public void setInscricao(Inscricao inscricao) {
        this.inscricao = inscricao;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(String dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public String getStatusSupervisor() {
        return statusSupervisor;
    }

    public void setStatusSupervisor(String statusSupervisor) {
        this.statusSupervisor = statusSupervisor;
    }

    public String getStatusResponsavel() {
        return statusResponsavel;
    }

    public void setStatusResponsavel(String statusResponsavel) {
        this.statusResponsavel = statusResponsavel;
    }

    public String getObsResponsavel() {
        return obsResponsavel;
    }

    public void setObsResponsavel(String obsResponsavel) {
        this.obsResponsavel = obsResponsavel;
    }

    @Override
    public String toString() {
        return String.format(
                "Relatorio [id=%d, inscricao=%s, dataEnvio=%s, statusSupervisor=%s, statusResponsavel=%s]",
                id, inscricao, dataEnvio, statusSupervisor, statusResponsavel);
    }
}
