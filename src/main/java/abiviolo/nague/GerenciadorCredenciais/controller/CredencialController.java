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

import abiviolo.nague.GerenciadorCredenciais.credencial.Credencial;
import abiviolo.nague.GerenciadorCredenciais.credencial.CredencialRepository;
import abiviolo.nague.GerenciadorCredenciais.credencial.DadosAtualizacaoCredencial;
import abiviolo.nague.GerenciadorCredenciais.credencial.DadosCadastroCredencial;
import abiviolo.nague.GerenciadorCredenciais.servico.Servico;
import abiviolo.nague.GerenciadorCredenciais.servico.ServicoRepository;
import abiviolo.nague.GerenciadorCredenciais.usuario.Usuario;
import abiviolo.nague.GerenciadorCredenciais.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("credencial")
public class CredencialController {

	@Autowired
	private CredencialRepository repository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private ServicoRepository servicoRepository;

	@PostMapping
	@Transactional
	public ResponseEntity<Credencial> cadastrar(@RequestBody @Valid DadosCadastroCredencial dados) {
		// busca o usuário e o serviço donos da credencial (404 se não existirem)
		Usuario usuario = this.usuarioRepository.findById(dados.idUsuario())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário " + dados.idUsuario() + " não encontrado."));
		Servico servico = buscarServico(dados.idServico());

		Credencial c = this.repository.save(new Credencial(dados, usuario, servico));
		return ResponseEntity.status(HttpStatus.CREATED).body(c);
	}

	@GetMapping
	public List<Credencial> listar() {
		return this.repository.findAll();
	}

	@GetMapping("/{id}")
	public Credencial consultar(@PathVariable Integer id) {
		return buscar(id);
	}

	@PutMapping("/{id}")
	@Transactional
	public Credencial editar(@PathVariable Integer id, @RequestBody @Valid DadosAtualizacaoCredencial dados) {
		Credencial c = buscar(id);
		Servico servico = dados.idServico() != null ? buscarServico(dados.idServico()) : null;
		c.atualizar(dados, servico);
		return this.repository.saveAndFlush(c);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		this.repository.delete(buscar(id));
		return ResponseEntity.noContent().build();
	}

	private Credencial buscar(Integer id) {
		return this.repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Credencial " + id + " não encontrada."));
	}

	private Servico buscarServico(Integer id) {
		return this.servicoRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Serviço " + id + " não encontrado."));
	}
}
