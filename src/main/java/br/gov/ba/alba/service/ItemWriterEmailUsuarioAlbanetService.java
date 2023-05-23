package br.gov.ba.alba.service;

import java.util.List;

import javax.persistence.EntityManagerFactory;

import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;

public class ItemWriterEmailUsuarioAlbanetService implements ItemWriter<UsuarioAlbanet> {
	
	@Autowired
	@Qualifier("entityManagerFactory") 
	private EntityManagerFactory factory;	
	
	
	@Override
	@Transactional(transactionManager = "transactionManager")
	public void write(List<? extends UsuarioAlbanet> items) throws Exception {		
		 for(UsuarioAlbanet o : items)    {		   
			 if (o.getCodigo() != null ) {
				 
				 System.out.println("=====writer usuario email ======"+ o.getCodigo() + " = " + o.getNome());
				 
//				 JpaItemWriter<UsuarioAlbanet> writer =  new JpaItemWriterBuilder<UsuarioAlbanet>()
//		              .entityManagerFactory(factory)
//		              .build();	
//				 writer.write(items);	 
			 }
		 }
	}

}



