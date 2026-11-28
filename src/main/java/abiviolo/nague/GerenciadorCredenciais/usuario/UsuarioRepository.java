package abiviolo.nague.GerenciadorCredenciais.usuario;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
	// <classe da entidade, tipo do id>
}
