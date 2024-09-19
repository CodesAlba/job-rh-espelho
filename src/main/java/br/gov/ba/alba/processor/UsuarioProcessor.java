package br.gov.ba.alba.processor;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.Foto;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;
import br.gov.ba.alba.repository.AlbanetUsuarioRepository;
import br.gov.ba.alba.repository.UsuarioRepository;
import br.gov.ba.alba.service.EmailService;
import br.gov.ba.alba.service.FotoUsuarioService;
import br.gov.ba.alba.service.UsuarioAlbanetService;
import br.gov.ba.alba.service.UsuarioService;


public class UsuarioProcessor implements ItemProcessor<ServidorSincronizacaoRh, ServidorSincronizacaoRh> {
	
	private static final Logger log = LoggerFactory.getLogger(UsuarioProcessor.class);
	
	@Autowired
	private UsuarioRepository usuarioRepository; 
	
	@Autowired
	private EmailService senhaService;
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private FotoUsuarioService fotoUsuarioService;
	
	@Autowired
	private UsuarioAlbanetService usuarioAlbanetService;
	
	@Autowired
	private AlbanetUsuarioRepository usuarioAlbanetRepository;	

	
	
	public ServidorSincronizacaoRh process(final ServidorSincronizacaoRh servidorSincronizacaoRh) throws Exception {
		
		PessoaContato pessoaContato = new PessoaContato(); 
		
		UsuarioAlbanet usuarioAlbanet = new UsuarioAlbanet();
		
		Usuario usuario = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo());

		if (usuario == null) {
			usuario = usuarioService.setarInclusaoDoUsuario(servidorSincronizacaoRh);
			
			usuarioAlbanet = usuarioAlbanetService.setarDadosDoUsuarioAlbanet(servidorSincronizacaoRh);
			servidorSincronizacaoRh.setUsuarioAlbanet(usuarioAlbanet);
			
			ArquivoFisico arquivoFisicoFoto = fotoUsuarioService.setarArquivoFisicoFoto(usuario, servidorSincronizacaoRh);
			servidorSincronizacaoRh.setArquivoFisico(arquivoFisicoFoto);
				
			ConteudoArquivoFisico conteudoArquivoFisicoFoto = fotoUsuarioService.setarConteudoArquivoFisicoFoto(servidorSincronizacaoRh);
			servidorSincronizacaoRh.setConteudoArquivoFisico(conteudoArquivoFisicoFoto);
					
			 Foto fotoUsuario = fotoUsuarioService.setarFotoAlbanet(servidorSincronizacaoRh);
			 servidorSincronizacaoRh.setFotoUsuario(fotoUsuario);
	 
//			senhaService.enviarEmailUsuarioNovo(servidorSincronizacaoRh, usuario);	
			
		} else if (usuario.isSincronizacao()) {
			usuario = usuarioService.setarDadosDoUsuarioUpdate(usuario, servidorSincronizacaoRh);			
			UsuarioAlbanet userAlbanet = usuarioAlbanetRepository.buscarUsuarioComLotacao(Long.valueOf(servidorSincronizacaoRh.getCodigo()));  
			usuarioAlbanet = usuarioAlbanetService.setarDadosDoUsuarioAlbanetUpdate(userAlbanet, servidorSincronizacaoRh);
		}
		
		servidorSincronizacaoRh.setUsuario(usuario);
		
		servidorSincronizacaoRh.setUsuarioAlbanet(usuarioAlbanet);
		
		pessoaContato = usuarioService.setarDadosPessoaContato(usuario.getPessoaFisica().getPessoa(), servidorSincronizacaoRh);
		servidorSincronizacaoRh.setPessoaContato(pessoaContato);
		
		return servidorSincronizacaoRh;
	}	


}
