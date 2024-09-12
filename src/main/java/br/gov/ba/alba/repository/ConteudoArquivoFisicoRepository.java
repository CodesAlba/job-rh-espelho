package br.gov.ba.alba.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.ConteudoArquivoFisico;

public interface ConteudoArquivoFisicoRepository extends JpaRepository<ConteudoArquivoFisico, Long> {
	
}
