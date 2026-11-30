package com.baozistore.api.controller;

import com.baozistore.api.model.Produto;
import com.baozistore.api.repository.PedidoRepository;
import com.baozistore.api.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoRepository produtos;
	private final PedidoRepository pedidos;

	public ProdutoController(ProdutoRepository produtos, PedidoRepository pedidos) {
		this.produtos = produtos;
		this.pedidos = pedidos;
	}

	@PostMapping
	public ResponseEntity<Produto> cadastrar(@Valid @RequestBody Produto corpo) {
		corpo.setId(null);
		Produto salvo = produtos.save(corpo);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}

	@GetMapping
	public List<Produto> listar() {
		return produtos.findAll();
	}

	@GetMapping("/{id}")
	public Produto consultar(@PathVariable Long id) {
		return produtos.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
	}

	@PutMapping("/{id}")
	public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto corpo) {
		Produto atual = consultar(id);
		atual.setNome(corpo.getNome());
		atual.setPreco(corpo.getPreco());
		atual.setEstoque(corpo.getEstoque());
		return produtos.save(atual);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		if (!produtos.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado");
		}
		if (pedidos.existsByProdutoId(id)) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT, "Remova os pedidos deste produto antes de apagá-lo");
		}
		produtos.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
