package abiviolo.nague.GerenciadorCredenciais.servico;

import jakarta.validation.constraints.Size;

// Todos os campos são opcionais: só o que for enviado é alterado.
public record DadosAtualizacaoServico(
		@Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres.")
		String nome,

		@Size(max = 255, message = "O domínio deve ter no máximo 255 caracteres.")
		String dominioPrincipal,

		@Size(max = 255, message = "A URL deve ter no máximo 255 caracteres.")
		String urlPrincipal,

		@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
		String descricao) {

}
