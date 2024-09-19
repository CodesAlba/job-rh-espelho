package br.gov.ba.alba.step;

import javax.persistence.EntityManagerFactory;

import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.EmailTemporaria;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.dto.LotacaoDTO;
import br.gov.ba.alba.service.ItemWriterEmailUsuarioAlbanetService;
import br.gov.ba.alba.service.ItemWriterFotoWriterService;
import br.gov.ba.alba.service.ItemWriterGrupoAcessoUsuarioWriterService;
import br.gov.ba.alba.service.ItemWriterServidorSincronizacaoRhService;
import br.gov.ba.alba.service.ItemWriterSetorService;
import br.gov.ba.alba.service.ItemWriterUsuarioNopaperService;
import br.gov.ba.alba.service.ItemWriterUsuarioService;


@Component
public class SincronizacaoWriter {
	
	@Autowired
	EntityManagerFactory entityManagerFactory;
	
	@Autowired
	ItemWriterServidorSincronizacaoRhService servidorSincronizacaoRhWriterService;
	
	@Autowired
	ItemWriterSetorService lotacaoWriterService;
	
	@Autowired
	ItemWriterUsuarioService usuarioAlbanetWriterService;
	
	@Autowired
	ItemWriterGrupoAcessoUsuarioWriterService grupoAcessoUsuarioWriterService;
	
	@Autowired
	ItemWriterFotoWriterService fotoWriterService;
	
	@Autowired
	ItemWriterUsuarioNopaperService usuarioNopaperService;	
	
	@Qualifier("servidorSincronizacaoRhItemWriter")
	@Bean
	public ItemWriter<ServidorSincronizacaoRh> servidorSincronizacaoRhItemWriter(@Qualifier(value = "entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new ItemWriterServidorSincronizacaoRhService();
	}
	
	@Qualifier("setorItemWriter")
	@Bean
	public ItemWriter<LotacaoDTO> writerJpaLotacao(@Qualifier(value = "entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new ItemWriterSetorService();
	}
	
	@Qualifier("usuarioItemWriter")
	@Bean
	public ItemWriter<ServidorSincronizacaoRh> writerJpaUsuario(@Qualifier(value = "entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new ItemWriterUsuarioService();
	}
	
	@Qualifier("grupoAcessoUsuarioItemWriter")
	@Bean
	public ItemWriter<Usuario> writerJpaAcessoGrupoUsuario(@Qualifier(value = "entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new ItemWriterGrupoAcessoUsuarioWriterService();
	}
	
	@Qualifier("envioEmailItemWriter")
	@Bean
	public ItemWriter<EmailTemporaria> writerJpaEmailUsuario(@Qualifier(value = "entityManagerFactory") EntityManagerFactory entityManagerFactory) {
		return new ItemWriterEmailUsuarioAlbanetService();
	}


}
