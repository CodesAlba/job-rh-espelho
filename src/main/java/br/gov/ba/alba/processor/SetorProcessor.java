package br.gov.ba.alba.processor;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.producao.Lotacao;
import br.gov.ba.alba.dto.LotacaoDTO;
import br.gov.ba.alba.repository.SetorRepository;


public class SetorProcessor implements ItemProcessor<LotacaoDTO, Setor> {
	
	public static String GABINETE = "G";
	public static String ADMINISTRATIVO = "A";
	
	private static final Logger log = LoggerFactory.getLogger(SetorProcessor.class);
	
	@Autowired
	private SetorRepository setorRepository;
	
	 @Override
	 public Setor process(final LotacaoDTO lotacaoDTO) throws Exception {   
	     	    	
    	Setor setor = new Setor();    
    	
    	List<Setor> listaSetores = setorRepository.findByCodigoRh(lotacaoDTO.getId());
	
  		if(listaSetores.isEmpty()) {	
  			Lotacao lotacao = new Lotacao();
  			lotacao.setCodigo(lotacaoDTO.getId().toString());
   			setor.setLotacao(lotacao);
   			
		 	if (lotacaoDTO.getSigla() == null  ||  lotacaoDTO.getSigla().isEmpty() ) {
		 		setor.setSigla("NAO INFORMADA RH");
		 	}else {
		 		setor.setSigla(lotacaoDTO.getSigla());
		 	}
		 	
  			setor.setCodigoRh(lotacaoDTO.getId());
		 	setor.setNome(lotacaoDTO.getNome());
  			setor.setStatus("A"); 	
  			
  			if (setor.getNome().contains("GAB ")) {
  				setor.setTipoSetor(GABINETE);
  			}else {
  				setor.setTipoSetor(ADMINISTRATIVO);				
  			}
  				  			
  			log.info("-- Setor INCLUÍDO -------------------->" + setor.getNome() +" ===== "+setor.getSigla()+ " ===== "+ setor.getCodigoRh());
  			
  	  		return setor;
		}
  		return null;
	 } 
	 

}
