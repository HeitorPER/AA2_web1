package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.LogErro;
import br.ufscar.dc.dsw.AA2.model.Usuario;

public interface ILogErroDAO extends CrudRepository<LogErro, Long> {

    @Query("SELECT l FROM LogErro l WHERE l.timestamp >= ?1 AND l.timestamp <= ?2")
    List<LogErro> findByTimestampBetween(String inicio, String fim);

    @Query("SELECT l FROM LogErro l WHERE l.usuario = ?1")
    List<LogErro> findByUsuario(Usuario usuario);
}
