package br.gov.ba.alba.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.persistence.EntityManagerFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import br.gov.ba.al.albamodel.Pessoa;
import br.gov.ba.al.albamodel.PessoaContato;
import br.gov.ba.al.albamodel.PessoaFisica;
import br.gov.ba.al.albamodel.PublicoMensagem;
import br.gov.ba.al.albamodel.Setor;
import br.gov.ba.al.albamodel.TipoContato;
import br.gov.ba.al.albamodel.TipoPessoa;
import br.gov.ba.al.albamodel.Unidade;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.al.albamodel.producao.UsuarioAlbanet;
import br.gov.ba.alba.repository.PessoaContatoRepository;
import br.gov.ba.alba.repository.SetorRepository;
import br.gov.ba.alba.repository.UnidadeRepository;
import br.gov.ba.alba.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	public static String  LOTACAO_NAO_IDENTIFICADA   = "CP LOTAÇÃO NÃO IDENTIFICADA";
	
	public static String REG_ESP_DE_DIREITO_ADMINISTRAT = "REG ESP DE DIREITO ADMINISTRAT";
	
	private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);	
	
	@Autowired
	@Qualifier("entityManagerFactory") 
	private EntityManagerFactory factory;	
	
	@Autowired
	private UnidadeRepository unidadeRepository;

	@Autowired
	private SetorRepository setorRepository;
	
	@Autowired
	private UsuarioRepository usuarioRepository;
		
	@Autowired
	private PessoaContatoRepository pessoaContatoRepository;

	
	
	public Usuario setarInclusaoDoUsuario(ServidorSincronizacaoRh servidorSincronizacaoRh) {	
        log.info("-- UsuarioService -- INCLUSÃO ------->" + servidorSincronizacaoRh.getCodigo() );	
		Pessoa pessoa = setarDadosPessoa();		
		PessoaFisica pessoaFisica = setarDadosPessoaFisica(pessoa, servidorSincronizacaoRh);		
		Usuario usuario = setarDadosUsuario(pessoaFisica, servidorSincronizacaoRh);		
		return usuario;				
	}

	
	public Pessoa  setarDadosPessoa() {		
		Pessoa pessoa = new Pessoa();		
		pessoa.setTipoPessoa(TipoPessoa.F);
		pessoa.setDataCadastro(LocalDateTime.now());			
		return pessoa;
	}
	
	public PessoaFisica  setarDadosPessoaFisica(Pessoa pessoa, ServidorSincronizacaoRh servidorSincronizacaoRh) {	
		PessoaFisica pessoaFisica = new PessoaFisica();
		pessoaFisica.setPessoa(pessoa);
		pessoaFisica.setCpf(servidorSincronizacaoRh.getCpf());
		pessoaFisica.setNome(servidorSincronizacaoRh.getNome());
		pessoaFisica.setRefeitorio("N");

		return pessoaFisica;
	}
		

	public Usuario setarDadosUsuario(PessoaFisica pessoaFisica, ServidorSincronizacaoRh servidorSincronizacaoRh) {
		Usuario usuario = new Usuario();
		usuario.setPessoaFisica(pessoaFisica);
		usuario.setAtivo("A");
		usuario.setLogin(servidorSincronizacaoRh.getCodigo());
		usuario.setDataInicio(LocalDate.now());
		usuario.setSincronizacao(true);

		Unidade unidade = unidadeRepository.buscarUnidadePorNumero(servidorSincronizacaoRh.getUnidade_id());
		usuario.setUnidade(unidade);
		
		Setor setor = obterSetor(servidorSincronizacaoRh);
		usuario.setSetor(setor);
		
		return usuario;
	}	
	
	
	public Usuario setarDadosDoUsuarioUpdate(Usuario usuario , ServidorSincronizacaoRh servidorSincronizacaoRh) {	
        log.info("-- UPDATE---------------------------->" + servidorSincronizacaoRh.getCodigo() );
  		     
    	Setor setor = obterSetor(servidorSincronizacaoRh);
		if (setor.getNome().equals(REG_ESP_DE_DIREITO_ADMINISTRAT) ) {
			Usuario usuarioReda = usuarioRepository.buscarUsuarioPorLogin(servidorSincronizacaoRh.getCodigo().toString());		
			if (usuarioReda != null) {
				setor = usuarioReda.getSetor();
			}				
		}
		usuario.setSetor(setor);
        log.info("-- SETOR           ------------------>" + usuario.getSetor().getNome() + " === " + usuario.getSetor().getCodigoRh());
				
		if (usuario.getDataInicio() == null)	{		
			usuario.setDataInicio(LocalDate.now());
		}
		if ((usuario.getDataFim() == null) && (servidorSincronizacaoRh.getStatus().contains("D"))) {
			usuario.setDataFim(LocalDate.now());
		}
		
		PessoaFisica pessoaFisica = usuario.getPessoaFisica();
		pessoaFisica.setCpf(servidorSincronizacaoRh.getCpf());
		pessoaFisica.setNome(servidorSincronizacaoRh.getNome());
		usuario.setPessoaFisica(pessoaFisica);		
		
		usuario.setAtivo(servidorSincronizacaoRh.getStatus());
		usuario.setLogin(servidorSincronizacaoRh.getCodigo());
		
		Unidade unidade = unidadeRepository.buscarUnidadePorNumero(servidorSincronizacaoRh.getUnidade_id());
		usuario.setUnidade(unidade);		

		return usuario;		
	}
	
	
	public Setor obterSetor(ServidorSincronizacaoRh servidorSincronizacaoRh) {

		Setor setorUsuario = new Setor();

		if ((servidorSincronizacaoRh.getLotacao_id() == null) || (servidorSincronizacaoRh.getLotacao_id().equals(0L))) {
			List<Setor> setorSemLotacao = setorRepository.buscarSetorPorNome(LOTACAO_NAO_IDENTIFICADA);
			setorUsuario = setorSemLotacao.get(0);
		} else {
			List<Setor> listaSetores = setorRepository.findByCodigoRh(servidorSincronizacaoRh.getLotacao_id());
			if (!listaSetores.isEmpty()) {
				setorUsuario = listaSetores.get(0);
			}
		}
		return setorUsuario;
	}
	
	public PessoaContato setarDadosPessoaContato(Pessoa pessoa, ServidorSincronizacaoRh servidorSincronizacaoRh) {		

		PessoaContato pessoaContato = new PessoaContato();	
		
		if (pessoa.getCodigo() != null) {
			List<PessoaContato> contatos  =  pessoaContatoRepository.buscarEmailPrincipal(pessoa);	
			if ( !contatos.isEmpty()) {
				pessoaContato = contatos.get(0);				
			}
		}
		
		TipoContato tipoContatoEmail = TipoContato.valueOf("EMAIL");	
		pessoaContato.setTipoContato(tipoContatoEmail);		
		
		pessoaContato.setPessoa(pessoa);
		pessoaContato.setPrincipal(true);
		if (servidorSincronizacaoRh.getEmail() == null ) {
			pessoaContato.setContato(gerarEmail().toLowerCase());	
		} else {
			pessoaContato.setContato(servidorSincronizacaoRh.getEmail().toLowerCase());		
		}	
		return pessoaContato;
	}
	
	
	public String    tratarEmail(String email) {
		if (email == null ) {
			email = gerarEmail();
		}
		return email;
	}
	

    public String gerarEmail() {    	
    	String email = null;    	
        UUID uuid = UUID.randomUUID();
        String uuidString = uuid.toString();        
		email = uuidString + "@jobrh.ba.gov.br";		
		System.out.println("===== Usuario sem email. Email gerado pelo JOB ====> " + email );		
		return email;
		
	}
	
	
}
