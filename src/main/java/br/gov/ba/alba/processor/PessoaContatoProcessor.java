package br.gov.ba.alba.processor;


import java.util.UUID;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.Pessoa;
import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.al.albamodel.TipoContato;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.UsuarioRepository;
import br.gov.ba.alba.service.EmailService;
import br.gov.ba.alba.service.UsuarioService;


public class PessoaContatoProcessor implements ItemProcessor<ServidorSincronizacaoRh, PessoaContato> {
	
	@Autowired
	private UsuarioRepository usuarioRepository; 
	
	@Autowired
	private EmailService senhaService;
	
	
	public PessoaContato process(final ServidorSincronizacaoRh servidorSincronizacaoRh) throws Exception {   
		
		PessoaContato pessoaContato = new PessoaContato();
		
		Usuario usuario = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo());		
		if(usuario.isSincronizacao()) {
			pessoaContato = setarDadosPessoaContato(usuario.getPessoaFisica().getPessoa(), servidorSincronizacaoRh);
//			senhaService.enviarEmailUsuarioNovo(userAlbanetNovo);		
		}
		
		return pessoaContato;		
	}	
	

	public PessoaContato setarDadosPessoaContato(Pessoa pessoa, ServidorSincronizacaoRh servidorSincronizacaoRh) {		
		PessoaContato pessoaContato = new PessoaContato();		
		pessoaContato.setPessoa(pessoa);
		pessoaContato.setTipoContato(TipoContato.EMAIL);
		pessoaContato.setPrincipal(true);
		if (servidorSincronizacaoRh.getEmail() == null ) {
			pessoaContato.setContato(gerarEmail().toLowerCase());	
		} else {
			pessoaContato.setContato(servidorSincronizacaoRh.getEmail().toLowerCase());		
		}	
		return pessoaContato;
	}
	
	
    public String gerarEmail() {    	
    	String email = null;    	
        UUID uuid = UUID.randomUUID();
        String uuidString = uuid.toString();        
		email = uuidString + "@jobrh.ba.gov.br";		
		System.out.println("===== Usuario sem email. Email gerado pelo JOB ====> " + email );		
		return email;		
	}
	
	
}
