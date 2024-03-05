package br.gov.ba.alba.repository.unidadeusuario;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.producao.UnidadeUsuario;

public class UnidadeUsuarioRepositoryImpl implements UnidadeUsuarioRepositoryQueries {
	
	@PersistenceContext
	@Autowired
	private EntityManager manager;
	
	
	@Override
	public UnidadeUsuario buscarUnidadeUsuarioPorNome(String nome) {		
		
		try {	
				StringBuilder sql = new StringBuilder();    
				sql.append(" select unidade from UnidadeUsuario unidade   where unidade.nome = :nome  ");    
				UnidadeUsuario unidadeUsuario  = manager.createQuery(sql.toString(), UnidadeUsuario.class)
							.setParameter("nome", nome)
							.setMaxResults(1)
							.getSingleResult();
    
				return unidadeUsuario;
		} catch (NoResultException e) {
			return null;
		}
	}
	

}
