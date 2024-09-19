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
import br.gov.ba.alba.service.SetorService;


public class SetorProcessor implements ItemProcessor<LotacaoDTO, LotacaoDTO> {
	

	
	private static final Logger log = LoggerFactory.getLogger(SetorProcessor.class);
	
	@Autowired
	private SetorRepository setorRepository;
	
	@Autowired
	private SetorService setorService;
	
	 @Override
	 public LotacaoDTO process(final LotacaoDTO lotacaoDTO) throws Exception {   
	     	    	
    	Setor setor = new Setor();       	
    	Lotacao lotacaoAlbanet = new Lotacao();
    	
    	List<Setor> listaSetores = setorRepository.findByCodigoRh(lotacaoDTO.getId());
	
  		if(listaSetores.isEmpty()) {	  			
  			setor = setorService.setarSetor(lotacaoDTO);  			
  			lotacaoAlbanet = setorService.setarLotacaoAlbanet(lotacaoDTO);
  			lotacaoDTO.setSetor(setor);
  			lotacaoDTO.setLotacao(lotacaoAlbanet);
  			
  			log.info("-- Setor INCLUÍDO -------------------->" + setor.getNome() +" ===== "+setor.getSigla()+ " ===== "+ setor.getCodigoRh());
  			
  	  		return lotacaoDTO;
		}
  		return null;
	 } 
	 

}
