package br.ufscar.dc.dsw.AA2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario aluno;

    @ManyToOne
    private Oferta oferta;

    @ManyToOne
    private Usuario professorSupervisor;

    @Column(name = "mStatus")
    private String status = "PENDENTE";

    private String dataInscricao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getAluno() {
        return aluno;
    }

    public void setAluno(Usuario aluno) {
        this.aluno = aluno;
    }

    public Oferta getOferta() {
        return oferta;
    }

    public void setOferta(Oferta oferta) {
        this.oferta = oferta;
    }

    public Usuario getProfessorSupervisor() {
        return professorSupervisor;
    }

    public void setProfessorSupervisor(Usuario professorSupervisor) {
        this.professorSupervisor = professorSupervisor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDataInscricao() {
        return dataInscricao;
    }

    public void setDataInscricao(String dataInscricao) {
        this.dataInscricao = dataInscricao;
    }

    @Override
    public String toString() {
        return String.format("Inscricao [id=%d, aluno=%s, oferta=%s, status=%s, dataInscricao=%s]",
                id, aluno, oferta, status, dataInscricao);
    }
}
