package com.saori.PrjCadFornecedor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saori.PrjCadFornecedor.Services.FornecedorServices;
import com.saori.PrjCadFornecedor.entities.Fornecedor;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

	private final FornecedorServices fornecedorServices;

	@Autowired
	public FornecedorController(FornecedorServices fornecedorServices) {
		this.fornecedorServices = fornecedorServices;
	}

	@PostMapping
	public Fornecedor criarFornecedor(@RequestBody Fornecedor fornecedor) {
		return fornecedorServices.salvarFornecedor(fornecedor);
	}

	@GetMapping("/{id}")
	public Fornecedor buscaFornecedorPorId(@PathVariable Long id) {
		return fornecedorServices.getFornecedorById(id);

	}

	@GetMapping
	public List<Fornecedor> listarTodosFornecedores() {
		return fornecedorServices.getAllFornecedores();
	}

	@DeleteMapping
	public void deleFornecedores(@PathVariable Long id) {
		fornecedorServices.deletarFornecedores(id);
	}

}