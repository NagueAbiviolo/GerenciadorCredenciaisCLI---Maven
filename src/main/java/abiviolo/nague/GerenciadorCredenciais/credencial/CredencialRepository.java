package abiviolo.nague.GerenciadorCredenciais.credencial;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CredencialRepository extends JpaRepository<Credencial, Integer> {
	// <classe da entidade, tipo do id>
}
