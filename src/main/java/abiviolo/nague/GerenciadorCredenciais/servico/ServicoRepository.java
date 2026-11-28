package abiviolo.nague.GerenciadorCredenciais.servico;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository<Servico, Integer> {
	// <classe da entidade, tipo do id>
}
