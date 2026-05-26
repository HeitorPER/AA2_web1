package br.ufscar.dc.dsw.AA2.repositories;

import java.util.Date;
import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IRelatorioDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.Relatorio;

@Repository
public class RelatorioRepository {

    private IRelatorioDAO relatorioDAO;
    private Logger logger = LoggerFactory.getLogger(RelatorioRepository.class);

    public RelatorioRepository(IRelatorioDAO relatorioDAO) {
        this.relatorioDAO = relatorioDAO;
    }

    public void save(Relatorio relatorio) {
        logger.info("---- RelatorioRepository.save() ----");
        relatorio.setDataEnvio((new Date()).toString());
        logger.info(relatorio.toString());
        relatorioDAO.save(relatorio);
    }

    public List<Relatorio> getAll() {
        logger.info("---- RelatorioRepository.getAll() ----");
        return (List<Relatorio>) relatorioDAO.findAll();
    }

    public Relatorio findByInscricao(Inscricao inscricao) {
        logger.info("---- RelatorioRepository.findByInscricao() ----");
        return relatorioDAO.findByInscricao(inscricao);
    }

    public List<Relatorio> findByStatusSupervisor(String statusSupervisor) {
        logger.info("---- RelatorioRepository.findByStatusSupervisor() ----");
        return relatorioDAO.findByStatusSupervisor(statusSupervisor);
    }

    public List<Relatorio> findByStatusResponsavel(String statusResponsavel) {
        logger.info("---- RelatorioRepository.findByStatusResponsavel() ----");
        return relatorioDAO.findByStatusResponsavel(statusResponsavel);
    }
}
