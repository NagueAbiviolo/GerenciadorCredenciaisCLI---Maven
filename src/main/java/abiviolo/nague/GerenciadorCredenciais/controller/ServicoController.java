package abiviolo.nague.GerenciadorCredenciais.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import abiviolo.nague.GerenciadorCredenciais.servico.DadosAtualizacaoServico;
import abiviolo.nague.GerenciadorCredenciais.servico.DadosCadastroServico;
import abiviolo.nague.GerenciadorCredenciais.servico.Servico;
import abiviolo.nague.GerenciadorCredenciais.servico.ServicoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("servico")
public class ServicoController {

	@Autowired
	private ServicoRepository repository;

	@PostMapping
	@Transactional
	public ResponseEntity<Servico> cadastrar(@RequestBody @Valid DadosCadastroServico dados) {
		Servico s = this.repository.save(new Servico(dados));
		return ResponseEntity.status(HttpStatus.CREATED).body(s);
	}

	@GetMapping
	public List<Servico> listar() {
		return this.repository.findAll();
	}

	@GetMapping("/{id}")
	public Servico consultar(@PathVariable Integer id) {
		return buscar(id);
	}

	@PutMapping("/{id}")
	@Transactional
	public Servico editar(@PathVariable Integer id, @RequestBody @Valid DadosAtualizacaoServico dados) {
		Servico s = buscar(id);
		s.atualizar(dados);
		return this.repository.saveAndFlush(s);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		this.repository.delete(buscar(id));
		this.repository.flush();
		return ResponseEntity.noContent().build();
	}

	private Servico buscar(Integer id) {
		return this.repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Serviço " + id + " não encontrado."));
	}
}
