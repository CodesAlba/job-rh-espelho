package br.gov.ba.alba.repository.unidade;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.gov.ba.al.albamodel.Unidade;

public class UnidadeRepositoryImpl implements UnidadeRepositoryQueries {
	
	@PersistenceContext
	private EntityManager manager;
	
	
	@Override
	public Unidade buscarUnidadePorNumero(Long numero) {
		
		Unidade unidade = new Unidade();
		
		unidade =  manager.createQuery("select unidade from Unidade unidade where unidade.numeroUnidade = :numero", Unidade.class)
				.setParameter("numero", numero)
				.getSingleResult();	
		
		return	unidade;
	}
	
	

}
