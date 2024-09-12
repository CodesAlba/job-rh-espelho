package br.gov.ba.alba.config;


import java.text.SimpleDateFormat;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.job.flow.FlowExecutionStatus;
import org.springframework.batch.core.job.flow.JobExecutionDecider;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import br.gov.ba.alba.listener.InicializacaoFinalizacaoListener;
import br.gov.ba.alba.processor.UsuarioProcessor;
import br.gov.ba.alba.processor.AtualizacaoUsuarioAlbanetProcessor;
import br.gov.ba.alba.processor.CatracaAtualizarPessoaProcessor;
import br.gov.ba.alba.processor.CatracaCredencialPessoaProcessor;
import br.gov.ba.alba.processor.EmailExclusaoProcessor;
import br.gov.ba.alba.processor.FotoProcessor;
import br.gov.ba.alba.processor.GrupoAcessoUsuarioProcessor;
import br.gov.ba.alba.processor.NopaperCargoGetProcessor;
import br.gov.ba.alba.processor.NopaperCargoProcessor;
import br.gov.ba.alba.processor.NopaperGrupoGetProcessor;
import br.gov.ba.alba.processor.NopaperGrupoProcessor;
import br.gov.ba.alba.processor.NopaperUsuarioProcessor;
import br.gov.ba.alba.processor.PaperlessDepartamentoProcessor;
import br.gov.ba.alba.processor.PaperlessUsuarioPerfilProcessor;
import br.gov.ba.alba.processor.PaperlessUsuarioProcessor;
import br.gov.ba.alba.processor.ServidorRhProcessor;
import br.gov.ba.alba.processor.SetorProcessor;
import br.gov.ba.alba.repository.ServidorSincronizacaoRhRepository;
import br.gov.ba.alba.service.ControleSincronizacaoRhService;
import br.gov.ba.alba.service.ReadRHService;


@Configuration 
@EnableBatchProcessing 
@EnableAutoConfiguration
public class BatchConfiguration {	
	
    @Autowired
    public JobBuilderFactory jobBuilderFactory;
 
    @Autowired
    public StepBuilderFactory stepBuilderFactory; 
    
    @Autowired
    private ControleSincronizacaoRhService controleSincronizacaoRhService;    
    
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
   	}	
	
	@Bean
	public SimpleDateFormat getDateFormat() {
		return new SimpleDateFormat();
	}	

	@Qualifier("servidorRhProcessor")
	@Bean
	public ServidorRhProcessor atualizarServidorRhProcessor(@Qualifier("servidorSincronizacaoRhRepository") ServidorSincronizacaoRhRepository servidorSincronizacaoRhRepository) {
		return new ServidorRhProcessor(); 
	}
	
	@Qualifier("setorProcessor")
	@Bean
	public SetorProcessor setorProcessor() {
	    return new SetorProcessor(); 
	}
	
	@Qualifier("usuarioProcessor")
	@Bean
	public UsuarioProcessor usuarioProcessor() {
	    return new UsuarioProcessor(); 
	}
	
	@Qualifier("grupoAcessoUsuarioProcessor")
	@Bean
	public GrupoAcessoUsuarioProcessor grupoAcessoUsuarioProcessor() {		
	    return new GrupoAcessoUsuarioProcessor(); 
	}
	
	@Qualifier("catracaCredencialPessoaProcessor")
	@Bean
	public CatracaCredencialPessoaProcessor catracaCredencialPessoaProcessor() {		
	    return new CatracaCredencialPessoaProcessor(); 
	}
	
	@Qualifier("catracaPessoaProcessor")
	@Bean
	public CatracaAtualizarPessoaProcessor catracaPessoaProcessor() {		
	    return new CatracaAtualizarPessoaProcessor(); 
	}
	
	@Qualifier("paperlessDepartamentoProcessor")
	@Bean
	public PaperlessDepartamentoProcessor paperlessDepartamentoProcessor() {		
	    return new PaperlessDepartamentoProcessor(); 
	}
	
	@Qualifier("paperlessUsuarioProcessor")
	@Bean
	public PaperlessUsuarioProcessor paperlessUsuarioProcessor() {		
	    return new PaperlessUsuarioProcessor(); 
	}
	
	@Qualifier("paperlessUsuarioPerfilProcessor")
	@Bean
	public PaperlessUsuarioPerfilProcessor paperlessUsuarioPerfilProcessor() {		
	    return new PaperlessUsuarioPerfilProcessor(); 
	}	
	
	@Qualifier("atualizacaoUsuarioAlbanetProcessor")
	@Bean
	public AtualizacaoUsuarioAlbanetProcessor atualizacaoUsuarioAlbanetProcessor() {		
	    return new AtualizacaoUsuarioAlbanetProcessor(); 
	}
	
	@Qualifier("nopaperCargoProcessor")
	@Bean
	public NopaperCargoProcessor nopaperCargoProcessor() {		
	    return new NopaperCargoProcessor(); 
	}
	
	@Qualifier("nopaperGrupoProcessor")
	@Bean
	public NopaperGrupoProcessor nopaperGrupoProcessor() {	
		return new NopaperGrupoProcessor(); 
	}
	
	@Qualifier("nopaperUsuarioProcessor")
	@Bean
	public NopaperUsuarioProcessor nopaperUsuarioProcessor() {	
		return new NopaperUsuarioProcessor(); 
	}
	
	@Qualifier("nopaperCargoGetProcessor")
	@Bean
	public NopaperCargoGetProcessor nopaperCargoGetProcessor() {	
		return new NopaperCargoGetProcessor(); 
	}
	@Qualifier("nopaperGrupoGetProcessor")
	@Bean
	public NopaperGrupoGetProcessor nopaperGrupoGetProcessor() {		
	    return new NopaperGrupoGetProcessor(); 
	}	
	
	@Qualifier("emailExclusaoProcessor")
	@Bean
	public EmailExclusaoProcessor emailExclusaoProcessor() {		
	    return new EmailExclusaoProcessor(); 
	}
	
	   
	@Qualifier("sincronizacaoRhJob")
    @Bean
	public Job job(InicializacaoFinalizacaoListener listener, 
			@Qualifier("servicoRhStep") Step servicoRhStep,			
			@Qualifier("setorStep") Step setorStep, 					
			@Qualifier("usuarioStep") Step usuarioStep,	
			@Qualifier("enviarEmailExclusaoStep") Step enviarEmailExclusaoStep,				
			@Qualifier("acessoUsuarioStep") Step acessoUsuarioStep,		
			@Qualifier("catracaPessoaStep") Step catracaPessoaStep,		
			@Qualifier("catracaCredencialPessoaStep") Step catracaCredencialPessoaStep,	
			@Qualifier("paperlessDepartamentoStep") Step paperlessDepartamentoStep,		
			@Qualifier("paperlessUsuarioStep") Step paperlessUsuarioStep,				
			@Qualifier("paperlessUsuarioPerfilStep") Step paperlessUsuarioPerfilStep,	
			@Qualifier("nopeperCargoStep") Step nopeperCargoStep, 			
			@Qualifier("nopeperCarregarTabelaUnidadeStep") Step nopeperCarregarTabelaUnidadeStep,			
			@Qualifier("nopeperGrupoStep") Step nopeperGrupoStep, 					
			@Qualifier("nopeperCarregarTabelaGrupoStep") Step nopeperCarregarTabelaGrupoStep,	    
			@Qualifier("nopeperUsuarioStep") Step nopeperUsuarioStep, 					
			@Qualifier("readRHService") ReadRHService readRHService )  throws Exception {	
        return jobBuilderFactory.get("job")
           	.incrementer(new RunIdIncrementer())
            .listener(listener)    
            
//	        .start(servicoRhStep) 
//	         .next(decider(readRHService)).on("CONTINUE").to(servicoRhStep)   
//	            .from(decider(readRHService)).on("STOPPED").end()            	
//	        	.from(decider(readRHService)).on("COMPLETED").to(setorStep) 
	        	
		        .start(setorStep) 
	         .next(usuarioStep)
	         .next(acessoUsuarioStep)  
//	         .next(catracaPessoaStep)
//	         .next(catracaCredencialPessoaStep)
//	         .next(nopeperCargoStep)     
//	 	     .next(nopeperGrupoStep) 
//	         .next(nopeperUsuarioStep) 
//	         .next(paperlessDepartamentoStep)
//	         .next(paperlessUsuarioStep)            
//	         .next(paperlessUsuarioPerfilStep) 
//	         .next(enviarEmailExclusaoStep)     
//            .end()  
            .build();
    }	
 
    
    @Bean
    public JobExecutionDecider decider( @Qualifier("readRHService") ReadRHService readRHService) {
      return new JobExecutionDecider() {
    	  
        int count = readRHService.zerarContadorPaginas();
        
        @Override
        public FlowExecutionStatus decide(JobExecution jobExecution, StepExecution stepExecution) {
        	
          if  ( readRHService.getPagina() == 1  ) {
            	boolean temParalelismo = false;    	
            	temParalelismo = controleSincronizacaoRhService.verificarJobExecution();
            	if  (temParalelismo)  {             		
            		readRHService.configurarParadadoJob();  
                    return new FlowExecutionStatus("STOPPED");
            	}        		
          }
          
          readRHService.obterProximaPagina();  
         
          count = readRHService.incrementarContadorPaginas();
        	
          if (count >= readRHService.getTotalPaginas()) {
            return new FlowExecutionStatus("COMPLETED");
          } else {
            return new FlowExecutionStatus("CONTINUE");
          }
        }
      };
    }
        

    // end::jobstep[]

    
}