package com.baozistore.api.controller;

import com.baozistore.api.model.Pedido;
import com.baozistore.api.repository.ClienteRepository;
import com.baozistore.api.repository.PedidoRepository;
import com.baozistore.api.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoRepository pedidos;
	private final ClienteRepository clientes;
	private final ProdutoRepository produtos;

	public PedidoController(PedidoRepository pedidos, ClienteRepository clientes, ProdutoRepository produtos) {
		this.pedidos = pedidos;
		this.clientes = clientes;
		this.produtos = produtos;
	}

	@PostMapping
	public ResponseEntity<Pedido> cadastrar(@Valid @RequestBody Pedido corpo) {
		validarReferencias(corpo.getClienteId(), corpo.getProdutoId());
		corpo.setId(null);
		Pedido salvo = pedidos.save(corpo);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}

	@GetMapping
	public List<Pedido> listar() {
		return pedidos.findAll();
	}

	@GetMapping("/{id}")
	public Pedido consultar(@PathVariable Long id) {
		return pedidos.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
	}

	@PutMapping("/{id}")
	public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody Pedido corpo) {
		Pedido atual = consultar(id);
		validarReferencias(corpo.getClienteId(), corpo.getProdutoId());
		atual.setClienteId(corpo.getClienteId());
		atual.setProdutoId(corpo.getProdutoId());
		atual.setQuantidade(corpo.getQuantidade());
		return pedidos.save(atual);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!pedidos.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado");
		}
		pedidos.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	private void validarReferencias(Long clienteId, Long produtoId) {
		if (!clientes.existsById(clienteId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente informado não existe");
		}
		if (!produtos.existsById(produtoId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto informado não existe");
		}
	}
}
