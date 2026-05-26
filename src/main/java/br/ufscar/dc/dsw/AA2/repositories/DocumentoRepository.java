package br.ufscar.dc.dsw.AA2.repositories;

import java.util.Date;
import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IDocumentoDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Documento;
import br.ufscar.dc.dsw.AA2.model.Inscricao;

@Repository
public class DocumentoRepository {

    private IDocumentoDAO documentoDAO;
    private Logger logger = LoggerFactory.getLogger(DocumentoRepository.class);

    public DocumentoRepository(IDocumentoDAO documentoDAO) {
        this.documentoDAO = documentoDAO;
    }

    public void save(Documento documento) {
        logger.info("---- DocumentoRepository.save() ----");
        documento.setDataEnvio((new Date()).toString());
        logger.info(documento.toString());
        documentoDAO.save(documento);
    }

    public List<Documento> getAll() {
        logger.info("---- DocumentoRepository.getAll() ----");
        return (List<Documento>) documentoDAO.findAll();
    }

    public List<Documento> findByInscricao(Inscricao inscricao) {
        logger.info("---- DocumentoRepository.findByInscricao() ----");
        return documentoDAO.findByInscricao(inscricao);
    }

    public List<Documento> findByInscricaoAndTipo(Inscricao inscricao, String tipo) {
        logger.info("---- DocumentoRepository.findByInscricaoAndTipo() ----");
        return documentoDAO.findByInscricaoAndTipo(inscricao, tipo);
    }
}
