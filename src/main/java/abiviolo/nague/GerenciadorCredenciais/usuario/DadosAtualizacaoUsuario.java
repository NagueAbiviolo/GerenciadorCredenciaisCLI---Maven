package abiviolo.nague.GerenciadorCredenciais.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Todos os campos são opcionais: só o que for enviado é alterado.
public record DadosAtualizacaoUsuario(
		@Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
		@Pattern(regexp = ".*\\S.*", message = "O nome não pode ficar em branco.")
		String nome,

		@Email(message = "Deve ser um email válido.")
		@Size(max = 150, message = "O email deve ter no máximo 150 caracteres.")
		String email,

		@Size(min = 8, max = 64, message = "A senha deve ter entre 8 e 64 caracteres.")
		@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
				message = "A senha deve conter pelo menos uma letra e um número.")
		String senha) {

}
