package br.gov.ba.alba.service;

import java.util.List;

import javax.persistence.EntityManagerFactory;

import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.ArquivoFisicoRepository;
import br.gov.ba.alba.repository.ConteudoArquivoFisicoRepository;
import br.gov.ba.alba.repository.UsuarioRepository;

@Service
public class ItemWriterFotoWriterService implements ItemWriter<ServidorSincronizacaoRh> {
	
	@Autowired
	@Qualifier("entityManagerFactory") 
	private EntityManagerFactory factory;	
	
	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private ArquivoFisicoRepository arquivoFisicoRepository;
	
	@Autowired
	private ConteudoArquivoFisicoRepository conteudoArquivoFisicoRepository;
	
	
	@Override
	@Transactional(transactionManager = "transactionManager")
	public void write(List<? extends ServidorSincronizacaoRh> items) throws Exception {		
		 for(ServidorSincronizacaoRh o : items)    {		   
			 if (o.getArquivoFisico() != null ) {				 
				 ArquivoFisico  arquivoFisico = o.getArquivoFisico();
				 arquivoFisicoRepository.saveAndFlush(arquivoFisico);
				 
				 ConteudoArquivoFisico conteudoArquivoFisico = o.getConteudoArquivoFisico();
				 conteudoArquivoFisico.setCodigoArquivoFisico(arquivoFisico.getCodigo());
				 conteudoArquivoFisicoRepository.saveAndFlush(conteudoArquivoFisico);
				 
				 Usuario usuario = o.getUsuario();
				 usuario.setBytesFoto(conteudoArquivoFisico);
				 usuarioRepository.save(usuario);
			 }
		 }
	}

}
