package abiviolo.nague.GerenciadorCredenciais.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosCadastroUsuario(
		@NotBlank(message = "O nome deve ser informado.")
		@Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
		String nome,

		@NotBlank(message = "O email deve ser informado.")
		@Email(message = "Deve ser um email válido.")
		@Size(max = 150, message = "O email deve ter no máximo 150 caracteres.")
		String email,

		@NotBlank(message = "A senha deve ser informada.")
		@Size(min = 8, max = 64, message = "A senha deve ter entre 8 e 64 caracteres.")
		@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
				message = "A senha deve conter pelo menos uma letra e um número.")
		String senha) {

}
