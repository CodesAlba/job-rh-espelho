package br.gov.ba.alba.processor;

import java.time.Duration;
import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;
import br.gov.ba.alba.dto.EsqueciSenhaDTO;
import br.gov.ba.alba.repository.AlbanetUsuarioRepository;
import br.gov.ba.alba.service.EmailService;

public class EmailExclusaoProcessor implements ItemProcessor<UsuarioAlbanet, UsuarioAlbanet> {
	
	@Autowired
	private EmailService emailService;
	
	
public UsuarioAlbanet process(final UsuarioAlbanet usuarioAlbanet) throws Exception {   		
		
		UsuarioAlbanet userAlbanet = new UsuarioAlbanet();
		
		Long quantidadeDias = null;
		
		quantidadeDias = calcularQuantidadeDias(usuarioAlbanet); 
		
		if (quantidadeDias > 30L) {
			System.out.println("====================>"+ usuarioAlbanet.getNome()+ " = "+ quantidadeDias);
			HttpServletRequest request = null;
			emailService.enviarEmailExonerado(usuarioAlbanet, request);
		}

		return userAlbanet;		
	}	


public Long calcularQuantidadeDias(UsuarioAlbanet usuarioAlbanet) {
	
	LocalDate dataHoje = LocalDate.now();
	LocalDate dataDemissao = usuarioAlbanet.getDataDemissao();
	
	Duration duracao = Duration.between(dataDemissao.atStartOfDay(), dataHoje.atStartOfDay() );  
	
	Long dias = duracao.toDays(); 
	
	return dias;
	
	
}




	

}
