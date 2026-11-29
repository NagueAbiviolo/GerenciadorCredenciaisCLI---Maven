package abiviolo.nague.GerenciadorCredenciais.usuario;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name = "usuarios")
public class Usuario {
	public Usuario(DadosCadastroUsuario dados) {
		this.nome = dados.nome();
		this.email = dados.email();
		this.senha = dados.senha();
		this.criadoEm = LocalDateTime.now();
	}

	public void atualizar(DadosAtualizacaoUsuario dados) {
		if (dados.nome() != null) {
			this.nome = dados.nome();
		}
		if (dados.email() != null) {
			this.email = dados.email();
		}
		if (dados.senha() != null) {
			this.senha = dados.senha();
		}
	}

	@Id // gera chave primária
	@GeneratedValue(strategy = GenerationType.IDENTITY) // gera chaves automaticamente
	@Column(name = "id_usuario")
	private Integer idUsuario;

	@Column(nullable = false, length = 100)
	private String nome;

	@Column(nullable = false, unique = true, length = 150)
	private String email;

	@JsonIgnore // não devolve a senha no JSON
	@ToString.Exclude
	@Column(nullable = false, length = 64)
	private String senha;

	@Column(name = "criado_em")
	private LocalDateTime criadoEm;

}
