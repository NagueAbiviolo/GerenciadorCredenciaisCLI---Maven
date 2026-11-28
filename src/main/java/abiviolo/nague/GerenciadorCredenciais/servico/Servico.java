package abiviolo.nague.GerenciadorCredenciais.servico;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "servicos")
public class Servico {
	public Servico(DadosCadastroServico dados) {
		this.nome = dados.nome();
		this.dominioPrincipal = dados.dominioPrincipal();
		this.urlPrincipal = dados.urlPrincipal();
		this.descricao = dados.descricao();
		this.criadoEm = LocalDateTime.now();
	}

	public void atualizar(DadosAtualizacaoServico dados) {
		if (dados.nome() != null) {
			this.nome = dados.nome();
		}
		if (dados.dominioPrincipal() != null) {
			this.dominioPrincipal = dados.dominioPrincipal();
		}
		if (dados.urlPrincipal() != null) {
			this.urlPrincipal = dados.urlPrincipal();
		}
		if (dados.descricao() != null) {
			this.descricao = dados.descricao();
		}
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_servico")
	private Integer idServico;

	@Column(nullable = false, length = 100)
	private String nome;

	@Column(name = "dominio_principal", nullable = false)
	private String dominioPrincipal;

	@Column(name = "url_principal")
	private String urlPrincipal;

	private String descricao;

	@Column(name = "criado_em")
	private LocalDateTime criadoEm;

}
