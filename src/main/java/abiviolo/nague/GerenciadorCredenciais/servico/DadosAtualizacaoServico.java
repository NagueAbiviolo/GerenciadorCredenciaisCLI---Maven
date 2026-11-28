package abiviolo.nague.GerenciadorCredenciais.servico;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Todos os campos são opcionais: só o que for enviado é alterado.
public record DadosAtualizacaoServico(
		@Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres.")
		@Pattern(regexp = ".*\\S.*", message = "O nome não pode ficar em branco.")
		String nome,

		@Size(max = 255, message = "O domínio deve ter no máximo 255 caracteres.")
		@Pattern(regexp = "^([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$",
				message = "Deve ser um domínio válido (ex.: github.com).")
		String dominioPrincipal,

		@Size(max = 255, message = "A URL deve ter no máximo 255 caracteres.")
		@Pattern(regexp = "^https?://\\S+$",
				message = "A URL deve começar com http:// ou https://.")
		String urlPrincipal,

		@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
		String descricao) {

}
