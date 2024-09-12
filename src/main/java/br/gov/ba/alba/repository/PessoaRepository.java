package br.gov.ba.alba.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

}
