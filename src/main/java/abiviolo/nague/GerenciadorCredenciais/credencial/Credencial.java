package abiviolo.nague.GerenciadorCredenciais.credencial;

import java.time.LocalDateTime;

import abiviolo.nague.GerenciadorCredenciais.servico.Servico;
import abiviolo.nague.GerenciadorCredenciais.usuario.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "credenciais")
public class Credencial {
	public Credencial(DadosCadastroCredencial dados, Usuario usuario, Servico servico) {
		this.usuario = usuario;
		this.servico = servico;
		this.titulo = dados.titulo();
		this.login = dados.login();
		this.senha = dados.senha();
		this.observacao = dados.observacao();
		this.favorita = dados.favorita() != null && dados.favorita();
		this.criadaEm = LocalDateTime.now();
	}

	public void atualizar(DadosAtualizacaoCredencial dados, Servico servico) {
		if (servico != null) {
			this.servico = servico;
		}
		if (dados.titulo() != null) {
			this.titulo = dados.titulo();
		}
		if (dados.login() != null) {
			this.login = dados.login();
		}
		if (dados.senha() != null) {
			this.senha = dados.senha();
		}
		if (dados.observacao() != null) {
			this.observacao = dados.observacao();
		}
		if (dados.favorita() != null) {
			this.favorita = dados.favorita();
		}
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_credencial")
	private Integer idCredencial;

	// Usuario 1 -> N Credencial
	@ManyToOne
	@JoinColumn(name = "id_usuario", nullable = false)
	private Usuario usuario;

	// Servico 1 -> N Credencial
	@ManyToOne
	@JoinColumn(name = "id_servico", nullable = false)
	private Servico servico;

	@Column(nullable = false, length = 100)
	private String titulo;

	@Column(nullable = false, length = 150)
	private String login;

	@ToString.Exclude
	@Column(nullable = false, length = 255)
	private String senha;

	@Column(length = 500)
	private String observacao;

	private Boolean favorita;

	@Column(name = "criada_em")
	private LocalDateTime criadaEm;

}
