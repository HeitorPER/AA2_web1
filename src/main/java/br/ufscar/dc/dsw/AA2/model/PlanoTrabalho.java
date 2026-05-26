package br.ufscar.dc.dsw.AA2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class PlanoTrabalho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "inscricao_id", unique = true)
    private Inscricao inscricao;

    private String descricao;
    private String dataEnvio;

    @Column(name = "mStatus")
    private String status = "PENDENTE";

    private String observacaoSupervisor;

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(String dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacaoSupervisor() {
        return observacaoSupervisor;
    }

    public void setObservacaoSupervisor(String observacaoSupervisor) {
        this.observacaoSupervisor = observacaoSupervisor;
    }

    @Override
    public String toString() {
        return String.format("PlanoTrabalho [id=%d, inscricao=%s, status=%s, dataEnvio=%s]",
                id, inscricao, status, dataEnvio);
    }
}
