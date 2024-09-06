package br.gov.ba.alba.processor;


import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.UsuarioRepository;
import br.gov.ba.alba.service.EmailService;
import br.gov.ba.alba.service.UsuarioService;


public class UsuarioProcessor implements ItemProcessor<ServidorSincronizacaoRh, Usuario> {
	
	@Autowired
	private UsuarioRepository usuarioRepository; 
	
	@Autowired
	private EmailService senhaService;
	
	@Autowired
	private UsuarioService usuarioService;
	
	
	public Usuario process(final ServidorSincronizacaoRh servidorSincronizacaoRh) throws Exception {   		
		
		Usuario usuario = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo()).get();
		
		if(usuario == null) {
			Usuario userNovo = new Usuario();
			userNovo = usuarioService.setarDadosDoUsuarioAlbanet(servidorSincronizacaoRh);
//			senhaService.enviarEmailUsuarioNovo(userAlbanetNovo);			
//			userAlbanet = userAlbanetNovo;	        	
		}else if(userAlbanet.isSincronizacao()) {
			userAlbanet = usuarioAlbanetService.setarDadosDoUsuarioAlbanetUpdate(userAlbanet, servidorSincronizacaoRh);
		}
		return usuario;		
	}	
	


}
