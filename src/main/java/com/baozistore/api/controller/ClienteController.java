package com.baozistore.api.controller;

import com.baozistore.api.model.Cliente;
import com.baozistore.api.repository.ClienteRepository;
import com.baozistore.api.repository.PedidoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

	private final ClienteRepository clientes;
	private final PedidoRepository pedidos;

	public ClienteController(ClienteRepository clientes, PedidoRepository pedidos) {
		this.clientes = clientes;
		this.pedidos = pedidos;
	}

	@PostMapping
	public ResponseEntity<Cliente> cadastrar(@Valid @RequestBody Cliente corpo) {
		corpo.setId(null);
		Cliente salvo = clientes.save(corpo);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}

	@GetMapping
	public List<Cliente> listar() {
		return clientes.findAll();
	}

	@GetMapping("/{id}")
	public Cliente consultar(@PathVariable Long id) {
		return clientes.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
	}

	@PutMapping("/{id}")
	public Cliente atualizar(@PathVariable Long id, @Valid @RequestBody Cliente corpo) {
		Cliente atual = consultar(id);
		atual.setNome(corpo.getNome());
		if (corpo.getClienteDesde() != null) {
			atual.setClienteDesde(corpo.getClienteDesde());
		}
		return clientes.save(atual);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!clientes.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
		}
		if (pedidos.existsByClienteId(id)) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT, "Remova os pedidos deste cliente antes de apagá-lo");
		}
		clientes.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
