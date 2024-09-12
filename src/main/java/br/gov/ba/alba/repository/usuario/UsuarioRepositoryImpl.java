package br.gov.ba.alba.repository.usuario;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.acordo.AditivoAcordo;
import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;

public class UsuarioRepositoryImpl implements UsuarioRepositoryQuery {
	
	@PersistenceContext
	@Autowired
	private EntityManager manager;
	
	
	@Override
	public Usuario buscarUsuarioPorLogin(String loginUsuario) {

		try {	
		
	    StringBuilder sB = new StringBuilder();
	      
        sB.append(" select usuario from {Usuario} usuario ")
	      .append(" join fetch usuario.pessoaFisica pessoaFisica ")
	      .append(" where lower(usuario.login) = lower(:loginUsuario)");
	      
         String query = sB.toString().replace("{Usuario}", Usuario.class.getSimpleName());

         Usuario usuario = manager
        		  .createQuery(query, Usuario.class)
				  .setParameter("loginUsuario", loginUsuario)
				  .getSingleResult();		

		 return usuario;	
         
	} catch (NoResultException e) {
		return null;
	}
	}


}
