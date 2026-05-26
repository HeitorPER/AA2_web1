package br.ufscar.dc.dsw.AA2.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import br.ufscar.dc.dsw.AA2.model.Usuario;

public interface IUsuarioDAO extends CrudRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u WHERE u.username = ?1")
    Usuario findByUsername(String username);

    @Query("SELECT u FROM Usuario u WHERE u.perfil = ?1")
    List<Usuario> findByPerfil(String perfil);

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.username = ?1")
    Long countByUsername(String username);

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.email = ?1")
    Long countByEmail(String email);
}
