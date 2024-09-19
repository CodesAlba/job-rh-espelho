package br.gov.ba.alba.service;

import java.util.List;

import javax.persistence.EntityManagerFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.Pessoa;
import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.al.albamodel.PessoaFisica;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.Foto;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;
import br.gov.ba.alba.repository.AlbanetUsuarioRepository;
import br.gov.ba.alba.repository.ArquivoFisicoRepository;
import br.gov.ba.alba.repository.ConteudoArquivoFisicoRepository;
import br.gov.ba.alba.repository.FotoRepository;
import br.gov.ba.alba.repository.PessoaContatoRepository;
import br.gov.ba.alba.repository.PessoaFisicaRepository;
import br.gov.ba.alba.repository.PessoaRepository;
import br.gov.ba.alba.repository.UsuarioRepository;

@Service
public class ItemWriterUsuarioService implements ItemWriter<ServidorSincronizacaoRh> {
	
	private static final Logger log = LoggerFactory.getLogger(ItemWriterUsuarioService.class);	
	
	@Autowired
	@Qualifier("entityManagerFactory") 
	private EntityManagerFactory factory;	
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private PessoaRepository  pessoaRepository; 
	
	@Autowired
	private PessoaFisicaRepository pessoaFisicaRepository;
		
	@Autowired
	private PessoaContatoRepository  pessoaContatoRepository; 
	
	@Autowired
	private ArquivoFisicoRepository arquivoFisicoRepository;
	
	@Autowired
	private ConteudoArquivoFisicoRepository conteudoArquivoFisicoRepository;
	
	@Autowired
	private AlbanetUsuarioRepository albanetUsuarioRepository; 
	
	@Autowired
	private FotoRepository fotoRepository;  
	
	
	@Override
	@Transactional(transactionManager = "transactionManager")
	public void write(List<? extends ServidorSincronizacaoRh> items) throws Exception {		
		 for(ServidorSincronizacaoRh o : items)    {		   
			 if (o.getUsuario() != null ) {				 
				 Pessoa pessoa = o.getUsuario().getPessoaFisica().getPessoa();
				 pessoaRepository.saveAndFlush(pessoa);
				 
				 PessoaFisica pessoaFisica =  o.getUsuario().getPessoaFisica(); 
				 pessoaFisica.setPessoa(pessoa);
				 pessoaFisicaRepository.saveAndFlush(pessoaFisica);
				 
				 Usuario usuario = o.getUsuario();
				 usuario.setPessoaFisica(pessoaFisica);
				 usuarioRepository.saveAndFlush(usuario);
				 
				 UsuarioAlbanet usuarioAlbanet = o.getUsuarioAlbanet();
				 albanetUsuarioRepository.saveAndFlush(usuarioAlbanet);

				 PessoaContato pessoaContato = o.getPessoaContato(); 
				 pessoaContato.setPessoa(pessoa);
				 pessoaContatoRepository.saveAndFlush(pessoaContato);	
				 
				 log.info("-- SAVE -- PESSOA CONTATO ----------->" + pessoaContato.getContato() + " == " + pessoaContato.getCodigo() + " == "+ pessoaContato.getTipoContato().getId() + "===" + pessoaContato.getTipoContato().getNome() + " === " + pessoaContato.getTipoContato().  ordinal());
			     log.info("-- SAVE -- USUARIO ------------------>" + usuario.getLogin() + " === " + usuario.getPessoaFisica().getCpf() + " === " );
				 
				 if (o.getArquivoFisico() != null ) {				 
					 ArquivoFisico  arquivoFisico = o.getArquivoFisico();
					 arquivoFisico.setUsuario(usuario);
					 arquivoFisicoRepository.saveAndFlush(arquivoFisico);
					 
					 ConteudoArquivoFisico conteudoArquivoFisico = o.getConteudoArquivoFisico();
					 conteudoArquivoFisico.setCodigoArquivoFisico(arquivoFisico.getCodigo());
					 conteudoArquivoFisicoRepository.saveAndFlush(conteudoArquivoFisico);
					 
					 usuario.setBytesFoto(conteudoArquivoFisico);
					 usuarioRepository.save(usuario);
					 
					 Foto foto = o.getFotoUsuario();
					 foto.setUsuarioAlbanet(usuarioAlbanet);
					 fotoRepository.saveAndFlush(foto);
					 log.info("-- SAVE -- FOTO USUARIO ------------->" + arquivoFisico.getNome() + " == CAF_CODIGO == " + conteudoArquivoFisico.getCodigoArquivoFisico() + "== ARF_CODIGO ==" + arquivoFisico.getCodigo());
				 }
			 }
		 }
	}

}
