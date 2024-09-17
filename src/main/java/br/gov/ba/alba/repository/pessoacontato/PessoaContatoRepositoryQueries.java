package br.gov.ba.alba.repository.pessoacontato;

import java.util.List;
import java.util.Optional;

import br.gov.ba.al.albamodel.Pessoa;
import br.gov.ba.al.albamodel.PessoaContato;

public interface PessoaContatoRepositoryQueries {

	public Optional<PessoaContato> buscarEmailPrincipalPorPessoa(Pessoa pessoa);

	public List<PessoaContato> buscarEmailPrincipal(Pessoa pessoa);
	
}
