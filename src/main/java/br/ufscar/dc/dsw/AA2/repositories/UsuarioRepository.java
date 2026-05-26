package br.ufscar.dc.dsw.AA2.repositories;

import java.util.List;

import br.ufscar.dc.dsw.AA2.dao.IUsuarioDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import br.ufscar.dc.dsw.AA2.model.Usuario;

@Repository
public class UsuarioRepository {

    private IUsuarioDAO usuarioDAO;
    private Logger logger = LoggerFactory.getLogger(UsuarioRepository.class);

    public UsuarioRepository(IUsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    public void save(Usuario usuario) {
        logger.info("---- UsuarioRepository.save() ----");
        logger.info(usuario.toString());
        usuarioDAO.save(usuario);
    }

    public List<Usuario> getAll() {
        logger.info("---- UsuarioRepository.getAll() ----");
        return (List<Usuario>) usuarioDAO.findAll();
    }

    public Usuario findByUsername(String username) {
        logger.info("---- UsuarioRepository.findByUsername() ----");
        return usuarioDAO.findByUsername(username);
    }

    public List<Usuario> findByPerfil(String perfil) {
        logger.info("---- UsuarioRepository.findByPerfil() ----");
        return usuarioDAO.findByPerfil(perfil);
    }

    public boolean existsByUsername(String username) {
        logger.info("---- UsuarioRepository.existsByUsername() ----");
        return usuarioDAO.countByUsername(username) > 0;
    }

    public boolean existsByEmail(String email) {
        logger.info("---- UsuarioRepository.existsByEmail() ----");
        return usuarioDAO.countByEmail(email) > 0;
    }
}
