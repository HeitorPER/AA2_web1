package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Oferta;
import br.ufscar.dc.dsw.AA2.model.Usuario;

public interface IOfertaDAO extends CrudRepository<Oferta, Long> {

    @Query("SELECT o FROM Oferta o WHERE o.status = ?1")
    List<Oferta> findByStatus(String status);

    @Query("SELECT o FROM Oferta o WHERE o.professorResponsavel = ?1")
    List<Oferta> findByProfessorResponsavel(Usuario professorResponsavel);

    @Query("SELECT o FROM Oferta o WHERE o.secretario = ?1")
    List<Oferta> findBySecretario(Usuario secretario);
}
