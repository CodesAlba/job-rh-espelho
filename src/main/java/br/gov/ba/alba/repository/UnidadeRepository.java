package br.gov.ba.alba.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.Unidade;
import br.gov.ba.alba.repository.unidade.UnidadeRepositoryQueries;


public interface UnidadeRepository extends JpaRepository<Unidade, Long> , UnidadeRepositoryQueries {


}
