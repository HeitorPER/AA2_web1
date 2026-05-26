package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Documento;
import br.ufscar.dc.dsw.AA2.model.Inscricao;

public interface IDocumentoDAO extends CrudRepository<Documento, Long> {

    @Query("SELECT d FROM Documento d WHERE d.inscricao = ?1")
    List<Documento> findByInscricao(Inscricao inscricao);

    @Query("SELECT d FROM Documento d WHERE d.inscricao = ?1 AND d.tipo = ?2")
    List<Documento> findByInscricaoAndTipo(Inscricao inscricao, String tipo);
}
