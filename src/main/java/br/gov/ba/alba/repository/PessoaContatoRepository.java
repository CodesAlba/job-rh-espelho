package br.gov.ba.alba.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.alba.repository.pessoacontato.PessoaContatoRepositoryQueries;

public interface PessoaContatoRepository extends JpaRepository<PessoaContato, Long> , PessoaContatoRepositoryQueries {

}
