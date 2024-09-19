package br.gov.ba.alba.service;

import java.util.List;

import javax.persistence.EntityManagerFactory;

import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.producao.Lotacao;
import br.gov.ba.alba.dto.LotacaoDTO;
import br.gov.ba.alba.repository.LotacaoRepository;
import br.gov.ba.alba.repository.SetorRepository;

@Service
public class ItemWriterSetorService implements ItemWriter<LotacaoDTO> {
	
	@Autowired
	@Qualifier("entityManagerFactory") 
	private EntityManagerFactory factory;	
	
	@Autowired
	private LotacaoRepository lotacaoRepository;
	
	@Autowired
	private SetorRepository setorRepository;
	
	
	@Override
	@Transactional(transactionManager = "transactionManager")
	public void write(List<? extends LotacaoDTO> items) throws Exception {		
		
		 for(LotacaoDTO o : items)    {		   
			 if (o.getNome() != null ) {

				 Setor setor = o.getSetor();
				 setorRepository.saveAndFlush(setor);
				 
				 System.out.println("======SAVE SETOR==========> " + setor.getNome() + " === " + setor.getSigla());
				 
				 Lotacao lotacao = o.getLotacao();
				 lotacaoRepository.saveAndFlush(lotacao);	
				 
				 System.out.println("======SAVE LOTACAO========> " + lotacao.getCodigo() + " === " + lotacao.getNome());
			}
		 }
	}

}
