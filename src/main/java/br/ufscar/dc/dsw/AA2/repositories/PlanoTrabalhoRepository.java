package br.ufscar.dc.dsw.AA2.repositories;

import java.util.Date;
import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IPlanoTrabalhoDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.PlanoTrabalho;

@Repository
public class PlanoTrabalhoRepository {

    private IPlanoTrabalhoDAO planoTrabalhoDAO;
    private Logger logger = LoggerFactory.getLogger(PlanoTrabalhoRepository.class);

    public PlanoTrabalhoRepository(IPlanoTrabalhoDAO planoTrabalhoDAO) {
        this.planoTrabalhoDAO = planoTrabalhoDAO;
    }

    public void save(PlanoTrabalho planoTrabalho) {
        logger.info("---- PlanoTrabalhoRepository.save() ----");
        planoTrabalho.setDataEnvio((new Date()).toString());
        logger.info(planoTrabalho.toString());
        planoTrabalhoDAO.save(planoTrabalho);
    }

    public List<PlanoTrabalho> getAll() {
        logger.info("---- PlanoTrabalhoRepository.getAll() ----");
        return (List<PlanoTrabalho>) planoTrabalhoDAO.findAll();
    }

    public PlanoTrabalho findByInscricao(Inscricao inscricao) {
        logger.info("---- PlanoTrabalhoRepository.findByInscricao() ----");
        return planoTrabalhoDAO.findByInscricao(inscricao);
    }

    public List<PlanoTrabalho> findByStatus(String status) {
        logger.info("---- PlanoTrabalhoRepository.findByStatus() ----");
        return planoTrabalhoDAO.findByStatus(status);
    }
}
