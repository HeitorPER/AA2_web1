package br.ufscar.dc.dsw.AA2.repositories;

import java.util.Date;
import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.ILogErroDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.LogErro;
import br.ufscar.dc.dsw.AA2.model.Usuario;

@Repository
public class LogErroRepository {

    private ILogErroDAO logErroDAO;
    private Logger logger = LoggerFactory.getLogger(LogErroRepository.class);

    public LogErroRepository(ILogErroDAO logErroDAO) {
        this.logErroDAO = logErroDAO;
    }

    public void save(LogErro logErro) {
        logger.info("---- LogErroRepository.save() ----");
        logErro.setTimestamp((new Date()).toString());
        logger.info(logErro.toString());
        logErroDAO.save(logErro);
    }

    public List<LogErro> getAll() {
        logger.info("---- LogErroRepository.getAll() ----");
        return (List<LogErro>) logErroDAO.findAll();
    }

    public List<LogErro> findByTimestampBetween(String inicio, String fim) {
        logger.info("---- LogErroRepository.findByTimestampBetween() ----");
        return logErroDAO.findByTimestampBetween(inicio, fim);
    }

    public List<LogErro> findByUsuario(Usuario usuario) {
        logger.info("---- LogErroRepository.findByUsuario() ----");
        return logErroDAO.findByUsuario(usuario);
    }
}
