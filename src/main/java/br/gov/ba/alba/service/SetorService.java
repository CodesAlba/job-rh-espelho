package br.gov.ba.alba.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.producao.Lotacao;
import br.gov.ba.alba.dto.LotacaoDTO;
import br.gov.ba.alba.repository.LotacaoRepository;


@Service
public class SetorService {
	
	public static String GABINETE = "G";
	public static String ADMINISTRATIVO = "A";
	
	@Autowired
	private LotacaoRepository lotacaoRepository;
	

	
	 public Lotacao   setarLotacaoAlbanet(LotacaoDTO lotacaoDTO)  {   
	     	    	
    	Lotacao lotacao = new Lotacao();    	
  		List<Lotacao> listaDTOLotacao  = lotacaoRepository.findBylotacaoCodigoRH(lotacaoDTO.getId());
  		
  		if(listaDTOLotacao.isEmpty()) {	
		 	
		 	if (lotacaoDTO.getSigla() == null  ||  lotacaoDTO.getSigla().isEmpty() ) {
		 		lotacao.setSigla("NAO INFORMADA RH");
		 	}else {
	  			lotacao.setSigla(lotacaoDTO.getSigla());
		 	}
		 	
  			lotacao.setNome(lotacaoDTO.getNome());
  			lotacao.setLotacaoCodigoRH(lotacaoDTO.getId());
  			lotacao.setCodigo(lotacaoDTO.getId().toString());
  			lotacao.setCodigoBackup(lotacaoDTO.getId().toString());

  			lotacao.setAtivo("S");
  			lotacao.setSetor("1");		
  			if(isGabinete(lotacao)) {
  				lotacao.setGabinete("1");
  			}else {
  				lotacao.setGabinete("0");
  			}	  		
		}
  		return lotacao;	       
	 } 
	 
	
	 public Setor setarSetor(LotacaoDTO lotacaoDTO) {

			Setor setor = new Setor();

			setor.setLotacao(lotacaoDTO.getId().toString());
			setor.setCodigoRh(lotacaoDTO.getId());
			setor.setNome(lotacaoDTO.getNome());
			setor.setStatus("A");

			if (lotacaoDTO.getSigla() == null || lotacaoDTO.getSigla().isEmpty()) {
				setor.setSigla("NAO INFORMADA RH");
			} else {
				setor.setSigla(lotacaoDTO.getSigla());
			}

			if (setor.getNome().contains("GAB ")) {
				setor.setTipoSetor(GABINETE);
			} else {
				setor.setTipoSetor(ADMINISTRATIVO);
			}

			return setor;
	}

	private boolean isGabinete(Lotacao lotacao) {
			return lotacao.getNome().contains("GAB ");
	}

}
