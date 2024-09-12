package br.gov.ba.alba.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.UsuarioRepository;
import br.gov.ba.alba.service.FotoUsuarioService;

public class FotoProcessor implements ItemProcessor<ServidorSincronizacaoRh, ServidorSincronizacaoRh> {
	

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private FotoUsuarioService fotoUsuarioService;
	
	private static final Logger log = LoggerFactory.getLogger(FotoProcessor.class);
	
	//DESATIVADO
	 @Override
	 public ServidorSincronizacaoRh process(final ServidorSincronizacaoRh servidorSincronizacaoRh) throws Exception { 
		 
//		 if ( (servidorSincronizacaoRh.getFoto() != null) && (!servidorSincronizacaoRh.getFoto().isEmpty()) ) {
//			 
//			 	log.info("-- FotoProcessor -------------------->" + servidorSincronizacaoRh.getCodigo());
//			 	
//				Usuario usuario = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo());
//				servidorSincronizacaoRh.setUsuario(usuario);	
//				
//			 	ArquivoFisico arquivoFisico = fotoUsuarioService.setarArquivoFisico(servidorSincronizacaoRh);
//				servidorSincronizacaoRh.setArquivoFisico(arquivoFisico);
//				
//				log.info("-- ARQUIVO_FISICO ------------------->" + servidorSincronizacaoRh.getArquivoFisico().getNome());
//				
//			 	ConteudoArquivoFisico conteudoArquivoFisico = fotoUsuarioService.setarConteudoArquivoFisico(servidorSincronizacaoRh);
//				servidorSincronizacaoRh.setConteudoArquivoFisico(conteudoArquivoFisico);
//		 }	
		 
		return servidorSincronizacaoRh;  
	 }

}



