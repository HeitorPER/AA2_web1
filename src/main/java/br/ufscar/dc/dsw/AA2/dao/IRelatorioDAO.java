package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.Relatorio;

public interface IRelatorioDAO extends CrudRepository<Relatorio, Long> {

    @Query("SELECT r FROM Relatorio r WHERE r.inscricao = ?1")
    Relatorio findByInscricao(Inscricao inscricao);

    @Query("SELECT r FROM Relatorio r WHERE r.statusSupervisor = ?1")
    List<Relatorio> findByStatusSupervisor(String statusSupervisor);

    @Query("SELECT r FROM Relatorio r WHERE r.statusResponsavel = ?1")
    List<Relatorio> findByStatusResponsavel(String statusResponsavel);
}
