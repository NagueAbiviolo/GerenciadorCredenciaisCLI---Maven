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

import abiviolo.nague.GerenciadorCredenciais.usuario.DadosAtualizacaoUsuario;
import abiviolo.nague.GerenciadorCredenciais.usuario.DadosCadastroUsuario;
import abiviolo.nague.GerenciadorCredenciais.usuario.Usuario;
import abiviolo.nague.GerenciadorCredenciais.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("usuario")
public class UsuarioController {

	@Autowired
	private UsuarioRepository repository;

	@PostMapping
	@Transactional
	public ResponseEntity<Usuario> cadastrar(@RequestBody @Valid DadosCadastroUsuario dados) {
		Usuario u = this.repository.save(new Usuario(dados));
		return ResponseEntity.status(HttpStatus.CREATED).body(u);
	}

	@GetMapping
	public List<Usuario> listar() {
		return this.repository.findAll();
	}

	@GetMapping("/{id}")
	public Usuario consultar(@PathVariable Integer id) {
		return buscar(id);
	}

	@PutMapping("/{id}")
	@Transactional
	public Usuario editar(@PathVariable Integer id, @RequestBody @Valid DadosAtualizacaoUsuario dados) {
		Usuario u = buscar(id);
		u.atualizar(dados);
		return this.repository.saveAndFlush(u);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		this.repository.delete(buscar(id));
		this.repository.flush();
		return ResponseEntity.noContent().build();
	}

	private Usuario buscar(Integer id) {
		return this.repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário " + id + " não encontrado."));
	}
}
