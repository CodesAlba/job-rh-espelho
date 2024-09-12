package br.gov.ba.alba.service;

import java.util.Random;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;
import br.gov.ba.alba.config.AlbaPasswordEnconder;
import br.gov.ba.alba.dto.EsqueciSenhaDTO;
import br.gov.ba.alba.mail.Mailer;
import br.gov.ba.alba.mail.ValidarEmailMail;


@Service
public class EmailService {

	@Autowired
	private AlbaPasswordEnconder passwordEncoder;
	
    @Autowired
    public Mailer mailer; 
    
    @Autowired
    public ValidarEmailMail validarEmailMail;
    
    @Autowired
    private UsuarioService usuarioAlbanetService;
    
	private static final Logger log = LoggerFactory.getLogger(EmailService.class);
    

	public Usuario salvarNovaSenhaProvisoria(EsqueciSenhaDTO esqueciSenhaDTO, Usuario usuario) {
		usuario.setSenha(passwordEncoder.encode(gerarNovaSenhaUsuario()));
		return usuario;
	}
    

    public String gerarNovaSenhaUsuario() {
    	String novaSenha;
    	UUID codigoAleatorio = UUID.randomUUID();
    	String alfaNumerico = codigoAleatorio.toString();
    	Random ultimoDigito = new Random();
    	Random penultimoDigito = new Random();	
    	novaSenha = alfaNumerico.substring(0,6)+ultimoDigito.nextInt(9)+penultimoDigito.nextInt(9);	   	 
    	return novaSenha ;	 		    
   }
    
    
    public void enviarEmailUsuarioNovo(ServidorSincronizacaoRh servidorSincronizacaoRh, Usuario usuario ) {    	

		if (   ( ( servidorSincronizacaoRh.getEmail() != null) )  &&  (!servidorSincronizacaoRh.getEmail().toString().isEmpty())  &&  ( servidorSincronizacaoRh.getStatus().equals("A")) ) {
			
			boolean emailValido = validarEmailMail.isValidEmailAddressRegex(servidorSincronizacaoRh.getEmail().toLowerCase());
			
			if (emailValido) {			
			 	log.debug("-- EmailProvisorioProcessor2 -------------------->" + servidorSincronizacaoRh.getCodigo()+ " - "+  servidorSincronizacaoRh.getEmail().toLowerCase() );
				HttpServletRequest request = null;
				EsqueciSenhaDTO esqueciSenhaDTO = new EsqueciSenhaDTO();
				esqueciSenhaDTO.setCadastro(servidorSincronizacaoRh.getCodigo().toString());
				esqueciSenhaDTO.setCpf(servidorSincronizacaoRh.getCpf());				
				String email = usuarioAlbanetService.tratarEmail(servidorSincronizacaoRh.getEmail().toLowerCase());
				esqueciSenhaDTO.setEmail(email.toLowerCase());				
				usuario = salvarNovaSenhaProvisoria(esqueciSenhaDTO, usuario);
				enviarEmail(esqueciSenhaDTO, usuario, request);
			}				
		}
    }
    
	
	public void enviarEmail(EsqueciSenhaDTO esqueciSenhaDTO, Usuario usuario, HttpServletRequest request) {
		String url = "";			
		mailer.enviarEmailNovaSenha(esqueciSenhaDTO, usuario, url);		
	}
	
	
	public 	void	enviarEmailExonerado(UsuarioAlbanet usuarioAlbanet, HttpServletRequest request) {
		String url = "";			
		mailer.enviarEmailParaExclusao(usuarioAlbanet, url);		
	}

	
	

}
