package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.Oferta;
import br.ufscar.dc.dsw.AA2.model.Usuario;

public interface IInscricaoDAO extends CrudRepository<Inscricao, Long> {

    @Query("SELECT i FROM Inscricao i WHERE i.aluno = ?1")
    List<Inscricao> findByAluno(Usuario aluno);

    @Query("SELECT i FROM Inscricao i WHERE i.oferta = ?1")
    List<Inscricao> findByOferta(Oferta oferta);

    @Query("SELECT i FROM Inscricao i WHERE i.professorSupervisor = ?1")
    List<Inscricao> findByProfessorSupervisor(Usuario professorSupervisor);

    @Query("SELECT i FROM Inscricao i WHERE i.aluno = ?1 AND i.oferta = ?2")
    Inscricao findByAlunoAndOferta(Usuario aluno, Oferta oferta);
}
