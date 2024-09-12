package br.gov.ba.alba.processor;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.UsuarioRepository;
import br.gov.ba.alba.service.EmailService;
import br.gov.ba.alba.service.FotoUsuarioService;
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
	
	
	public ServidorSincronizacaoRh process(final ServidorSincronizacaoRh servidorSincronizacaoRh) throws Exception {
		
		Usuario usuario = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo());

		if (usuario == null) {
			usuario = usuarioService.setarInclusaoDoUsuario(servidorSincronizacaoRh);

//			senhaService.enviarEmailUsuarioNovo(servidorSincronizacaoRh, usuario);	
			
			if ((servidorSincronizacaoRh.getFoto() != null) && (!servidorSincronizacaoRh.getFoto().isEmpty())) {
				ArquivoFisico arquivoFisicoFoto = fotoUsuarioService.setarArquivoFisicoFoto(usuario, servidorSincronizacaoRh);
				servidorSincronizacaoRh.setArquivoFisico(arquivoFisicoFoto);
				ConteudoArquivoFisico conteudoArquivoFisicoFoto = fotoUsuarioService.setarConteudoArquivoFisicoFoto(servidorSincronizacaoRh);
				servidorSincronizacaoRh.setConteudoArquivoFisico(conteudoArquivoFisicoFoto);
			}
		} else if (usuario.isSincronizacao()) {
			usuario = usuarioService.setarDadosDoUsuarioUpdate(usuario, servidorSincronizacaoRh);
		}

		servidorSincronizacaoRh.setUsuario(usuario);
		
		PessoaContato pessoaContato = usuarioService.setarDadosPessoaContato(usuario.getPessoaFisica().getPessoa(), servidorSincronizacaoRh);
		servidorSincronizacaoRh.setPessoaContato(pessoaContato);
		
		return servidorSincronizacaoRh;
	}	


}
