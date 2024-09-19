package br.gov.ba.alba.service;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.util.Base64;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.gov.ba.al.albamodel.ArquivoFisico;
import br.gov.ba.al.albamodel.ConteudoArquivoFisico;
import br.gov.ba.al.albamodel.TipoArquivo;
import br.gov.ba.al.albamodel.Usuario;
import br.gov.ba.al.albamodel.producao.Foto;
import br.gov.ba.al.albamodel.producao.ServidorSincronizacaoRh;
import br.gov.ba.alba.repository.UsuarioRepository;

@Service
public class FotoUsuarioService {
	
	private static final Logger log = LoggerFactory.getLogger(FotoUsuarioService.class);	
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	public static String  EXTENSAO_JPG   = "jpg";
		
	
	public ArquivoFisico setarArquivoFisicoFoto(Usuario usuario, ServidorSincronizacaoRh servidorSincronizacaoRh) {

		ArquivoFisico arquivoFisico = new ArquivoFisico();

		if ((servidorSincronizacaoRh.getFoto() != null) && (!servidorSincronizacaoRh.getFoto().isEmpty())) {
			arquivoFisico.setNome("Foto_" + servidorSincronizacaoRh.getCodigo());
			arquivoFisico.setTipo(TipoArquivo.I);
			arquivoFisico.setExtensao(EXTENSAO_JPG);
			arquivoFisico.setContentType(EXTENSAO_JPG);
			arquivoFisico.setDataCadastro(LocalDateTime.now());
			arquivoFisico.setDataCriacao(LocalDateTime.now());
			arquivoFisico.setUsuario(usuario);
		}
		return arquivoFisico;
	}
	

	public ConteudoArquivoFisico setarConteudoArquivoFisicoFoto(ServidorSincronizacaoRh servidorSincronizacaoRh) {

		ConteudoArquivoFisico conteudoArquivoFisico = new ConteudoArquivoFisico();

		if ((servidorSincronizacaoRh.getFoto() != null) && (!servidorSincronizacaoRh.getFoto().isEmpty())) {
			String fotoBase64 = servidorSincronizacaoRh.getFoto();
			Base64.Decoder mimeDecoder = java.util.Base64.getMimeDecoder();
			byte[] decodeFoto = null;

			try {
				decodeFoto = mimeDecoder.decode(fotoBase64);
			} catch (Exception e) {
				log.error("######## Não foi possível decodificar a foto" + e.getMessage());
			}
			conteudoArquivoFisico.setConteudo(decodeFoto);

	        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(decodeFoto);
			int size = byteArrayInputStream.available();
			if (size >= 5600000) {
				conteudoArquivoFisico.setConteudo(null);
			}
		}
		return conteudoArquivoFisico;
	}
	
	public Foto    setarFotoAlbanet(ServidorSincronizacaoRh servidorSincronizacaoRh) {		
		Foto fotoUsuario = new Foto();		
		fotoUsuario.setCodigo(Long.valueOf(servidorSincronizacaoRh.getCodigo()));
		fotoUsuario.setUsuarioAlbanet(servidorSincronizacaoRh.getUsuarioAlbanet());
		fotoUsuario.setConteudo(servidorSincronizacaoRh.getConteudoArquivoFisico().getConteudo());
		fotoUsuario.setTipo("W");
	 	return fotoUsuario;
	}

}
