package br.ufscar.dc.dsw.AA2.repositories;

import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IOfertaDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Oferta;
import br.ufscar.dc.dsw.AA2.model.Usuario;

@Repository
public class OfertaRepository {

    private IOfertaDAO ofertaDAO;
    private Logger logger = LoggerFactory.getLogger(OfertaRepository.class);

    public OfertaRepository(IOfertaDAO ofertaDAO) {
        this.ofertaDAO = ofertaDAO;
    }

    public void save(Oferta oferta) {
        logger.info("---- OfertaRepository.save() ----");
        logger.info(oferta.toString());
        ofertaDAO.save(oferta);
    }

    public List<Oferta> getAll() {
        logger.info("---- OfertaRepository.getAll() ----");
        return (List<Oferta>) ofertaDAO.findAll();
    }

    public List<Oferta> findByStatus(String status) {
        logger.info("---- OfertaRepository.findByStatus() ----");
        return ofertaDAO.findByStatus(status);
    }

    public List<Oferta> findByProfessorResponsavel(Usuario professorResponsavel) {
        logger.info("---- OfertaRepository.findByProfessorResponsavel() ----");
        return ofertaDAO.findByProfessorResponsavel(professorResponsavel);
    }

    public List<Oferta> findBySecretario(Usuario secretario) {
        logger.info("---- OfertaRepository.findBySecretario() ----");
        return ofertaDAO.findBySecretario(secretario);
    }
}
