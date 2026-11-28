package abiviolo.nague.GerenciadorCredenciais.credencial;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Todos os campos são opcionais: só o que for enviado é alterado.
// O dono (usuário) da credencial não pode ser trocado.
public record DadosAtualizacaoCredencial(
		@Positive(message = "O id do serviço deve ser positivo.")
		Integer idServico,

		@Size(max = 100, message = "O título deve ter no máximo 100 caracteres.")
		@Pattern(regexp = ".*\\S.*", message = "O título não pode ficar em branco.")
		String titulo,

		@Size(max = 150, message = "O login deve ter no máximo 150 caracteres.")
		@Pattern(regexp = ".*\\S.*", message = "O login não pode ficar em branco.")
		String login,

		@Size(max = 255, message = "A senha deve ter no máximo 255 caracteres.")
		@Pattern(regexp = ".*\\S.*", message = "A senha não pode ficar em branco.")
		String senha,

		@Size(max = 500, message = "A observação deve ter no máximo 500 caracteres.")
		String observacao,

		Boolean favorita) {

}
