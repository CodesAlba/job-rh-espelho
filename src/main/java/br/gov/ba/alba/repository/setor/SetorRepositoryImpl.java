package br.gov.ba.alba.repository.setor;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.acessoalba.Permissao;

public class SetorRepositoryImpl implements SetorRepositoryQueries{
	
	@PersistenceContext
	private EntityManager manager;
	

	
	@Override
	public Setor buscarSetor(Long codigo) {
		return manager.createQuery(
				"select setor from Setor setor where setor.codigo = :codigo", Setor.class)
				.setParameter("codigo", codigo)
				.getSingleResult();			
	}
	
	
	@Override
	public List<Setor> buscarSetorPorNome(String nome) {
		List<Setor> setores = new ArrayList<>();
		
		setores =  manager.createQuery(
				"select setor from Setor setor where setor.nome = :nome", Setor.class)
				.setParameter("nome", nome)
				.getResultList();	
		
		return	setores;
	}
	
	
	@Override
	public List<Setor> findAllPorNome() {
		try {		
		      StringBuilder sB = new StringBuilder();		      
		      sB.append("select setor from {Setor} setor  where setor.status = 'A'  order by setor.nome  ");	
		      
			  String queryFinal  = sB.toString().replace("{Setor}", Setor.class.getSimpleName());
            
			  return manager.createQuery(queryFinal.toString(), Setor.class)
			 		.getResultList();
           
		} catch (NoResultException e) {
			return null;
		}
	}
	
	
	@Override
	public Long buscarSetorDaRole(Permissao permissao) {
		
		StringBuilder sql = new StringBuilder();
		
		Long codigo = permissao.getCodigo();
		
		sql.append( " SELECT p.set_codigo FROM [Intranet].[acessoalba].[PERMISSAO_SETOR] p    where p.per_codigo =	:codigo	 "  );			
		
	    Query query = manager.createNativeQuery(sql.toString()); 
	    
		Integer codigoSetor = (Integer)  query.unwrap(org.hibernate.query.NativeQuery.class)
				.setParameter("codigo", codigo)
				.getSingleResult();   
	    
		return codigoSetor.longValue();
	}
	
	

}
