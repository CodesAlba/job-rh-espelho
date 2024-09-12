package br.gov.ba.alba.repository.usuario;

import br.gov.ba.al.albamodel.Usuario;

public interface UsuarioRepositoryQuery {
	
	public Usuario buscarUsuarioPorLogin(String loginUsuario);
	

}
