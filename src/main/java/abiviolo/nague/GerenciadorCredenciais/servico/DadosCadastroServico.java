package abiviolo.nague.GerenciadorCredenciais.servico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosCadastroServico(
		@NotBlank(message = "O nome deve ser informado.")
		@Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres.")
		String nome,

		@NotBlank(message = "O domínio principal deve ser informado.")
		@Size(max = 255, message = "O domínio deve ter no máximo 255 caracteres.")
		String dominioPrincipal,

		@Size(max = 255, message = "A URL deve ter no máximo 255 caracteres.")
		String urlPrincipal,

		@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
		String descricao) {

}
