package br.gov.ba.alba.repository.setor;

import java.util.List;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.acessoalba.Permissao;

public interface SetorRepositoryQueries {

	public Setor buscarSetor(Long codigo);	
	
	public List<Setor> findAllPorNome();

	public Long buscarSetorDaRole(Permissao permissao);

	public List<Setor> buscarSetorPorNome(String nome);
	
}
