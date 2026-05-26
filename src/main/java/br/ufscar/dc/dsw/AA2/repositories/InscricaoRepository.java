package br.ufscar.dc.dsw.AA2.repositories;

import java.util.Date;
import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IInscricaoDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Inscricao;
import br.ufscar.dc.dsw.AA2.model.Oferta;
import br.ufscar.dc.dsw.AA2.model.Usuario;

@Repository
public class InscricaoRepository {

    private IInscricaoDAO inscricaoDAO;
    private Logger logger = LoggerFactory.getLogger(InscricaoRepository.class);

    public InscricaoRepository(IInscricaoDAO inscricaoDAO) {
        this.inscricaoDAO = inscricaoDAO;
    }

    public void save(Inscricao inscricao) {
        logger.info("---- InscricaoRepository.save() ----");
        inscricao.setDataInscricao((new Date()).toString());
        logger.info(inscricao.toString());
        inscricaoDAO.save(inscricao);
    }

    public List<Inscricao> getAll() {
        logger.info("---- InscricaoRepository.getAll() ----");
        return (List<Inscricao>) inscricaoDAO.findAll();
    }

    public List<Inscricao> findByAluno(Usuario aluno) {
        logger.info("---- InscricaoRepository.findByAluno() ----");
        return inscricaoDAO.findByAluno(aluno);
    }

    public List<Inscricao> findByOferta(Oferta oferta) {
        logger.info("---- InscricaoRepository.findByOferta() ----");
        return inscricaoDAO.findByOferta(oferta);
    }

    public List<Inscricao> findByProfessorSupervisor(Usuario professorSupervisor) {
        logger.info("---- InscricaoRepository.findByProfessorSupervisor() ----");
        return inscricaoDAO.findByProfessorSupervisor(professorSupervisor);
    }

    public Inscricao findByAlunoAndOferta(Usuario aluno, Oferta oferta) {
        logger.info("---- InscricaoRepository.findByAlunoAndOferta() ----");
        return inscricaoDAO.findByAlunoAndOferta(aluno, oferta);
    }
}
