package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.PlanoTrabalho;

public interface IPlanoTrabalhoDAO extends CrudRepository<PlanoTrabalho, Long> {

    @Query("SELECT p FROM PlanoTrabalho p WHERE p.inscricao = ?1")
    PlanoTrabalho findByInscricao(Inscricao inscricao);

    @Query("SELECT p FROM PlanoTrabalho p WHERE p.status = ?1")
    List<PlanoTrabalho> findByStatus(String status);
}
