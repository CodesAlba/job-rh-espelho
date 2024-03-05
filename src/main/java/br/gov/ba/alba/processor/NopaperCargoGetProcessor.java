package br.gov.ba.alba.processor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import br.gov.ba.al.albamodel.UnidadeNopaper;
import br.gov.ba.al.albamodel.producao.UnidadeUsuario;
import br.gov.ba.alba.dto.ItemsCargo;
import br.gov.ba.alba.repository.UnidadeNopaperRepository;
import br.gov.ba.alba.repository.UnidadeUsuarioRepository;
import br.gov.ba.alba.service.NopaperRestService;

public class NopaperCargoGetProcessor implements ItemProcessor<UnidadeUsuario, List<UnidadeNopaper>> {
	
	@Autowired
	private NopaperRestService writeNopaperService;
	
	
	@Autowired
	private UnidadeUsuarioRepository unidadeUsuarioRepository;
	
	@Override
	public List<UnidadeNopaper> process(UnidadeUsuario item) throws Exception {
		
		List<UnidadeNopaper> listaUnidades = new ArrayList<UnidadeNopaper>();
		
		if (item.getCodigo().contentEquals("1")) {	
			List<ItemsCargo>  cargos = writeNopaperService.getCargoNopaper();	
			
			for (ItemsCargo items : cargos) {	
				
				System.out.println("===================UNIDADE == > " + items.getName()+ " == " + items.getId() + " == " + items.getTypeName());
				
				UnidadeNopaper unidade = new UnidadeNopaper();					
				UnidadeUsuario unidadeUsuario = unidadeUsuarioRepository.buscarUnidadeUsuarioPorNome(items.getName().toString());
				
						unidade.setCodigoUnidade(Long.parseLong(unidadeUsuario.getCodigo()));
						unidade.setExternalId(unidadeUsuario.getCodigo());						
						unidade.setIdNopaper(items.getId());
						unidade.setNomeNopaper(items.getName());
						unidade.setTypeIdNopaper(items.getId());						
						listaUnidades.add(unidade);								
			}
		}
	
		return listaUnidades;
	}
	

}
