package br.gov.ba.alba.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.alba.repository.setor.SetorRepositoryQueries;

public interface SetorRepository extends JpaRepository<Setor, Long>, SetorRepositoryQueries {	

	public List<Setor> findByStatus(String status);
	
	public List<Setor> findByCodigoRh(Long lotacaoCodigoRH);
	
}

