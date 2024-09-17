package br.gov.ba.alba.repository.pessoacontato;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import br.gov.ba.al.albamodel.Pessoa;
import br.gov.ba.al.albamodel.PessoaContato;

public class PessoaContatoRepositoryImpl implements PessoaContatoRepositoryQueries {
	
	@PersistenceContext
	private EntityManager manager;
	
	@Override
	public Optional<PessoaContato> buscarEmailPrincipalPorPessoa(Pessoa pessoa) {

		return manager
				.createQuery("select pessoaContato from PessoaContato pessoaContato  where pessoaContato.pessoa = :pessoa and pessoaContato.tipoContato = 2 and pessoaContato.principal = true ", PessoaContato.class)
				.setParameter("pessoa", pessoa)
				.getResultList().stream().findFirst();	

	}

	
	@Override
	public List<PessoaContato> buscarEmailPrincipal(Pessoa pessoa) {

		 List<PessoaContato> listaContatos = new ArrayList<>();
		
			try {
				
				listaContatos =  manager
						.createQuery("select pessoaContato from PessoaContato pessoaContato  where pessoaContato.pessoa = :pessoa and pessoaContato.tipoContato = 2 and pessoaContato.principal = true ", PessoaContato.class)
						.setParameter("pessoa", pessoa)
						.getResultList();
				
				return listaContatos;

			} catch (NoResultException e) {
				return null;
			}

	}

	
	
	
	

}
