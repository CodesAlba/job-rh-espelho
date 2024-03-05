package br.gov.ba.alba.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.gov.ba.al.albamodel.producao.UnidadeUsuario;
import br.gov.ba.alba.repository.unidadeusuario.UnidadeUsuarioRepositoryQueries;


public interface UnidadeUsuarioRepository extends JpaRepository<UnidadeUsuario, String> , UnidadeUsuarioRepositoryQueries {


}
