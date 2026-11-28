package abiviolo.nague.GerenciadorCredenciais.credencial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DadosCadastroCredencial(
		@NotNull(message = "O usuário deve ser informado.")
		@Positive(message = "O id do usuário deve ser positivo.")
		Integer idUsuario,

		@NotNull(message = "O serviço deve ser informado.")
		@Positive(message = "O id do serviço deve ser positivo.")
		Integer idServico,

		@NotBlank(message = "O título deve ser informado.")
		@Size(max = 100, message = "O título deve ter no máximo 100 caracteres.")
		String titulo,

		@NotBlank(message = "O login deve ser informado.")
		@Size(max = 150, message = "O login deve ter no máximo 150 caracteres.")
		String login,

		@NotBlank(message = "A senha deve ser informada.")
		@Size(max = 255, message = "A senha deve ter no máximo 255 caracteres.")
		String senha,

		@Size(max = 500, message = "A observação deve ter no máximo 500 caracteres.")
		String observacao,

		Boolean favorita) {

}
