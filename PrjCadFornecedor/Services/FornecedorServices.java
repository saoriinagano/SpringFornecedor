package com.saori.PrjCadFornecedor.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saori.PrjCadFornecedor.entities.Fornecedor;
import com.saori.PrjCadFornecedor.repositories.FornecedorRepository;

@Service
public class FornecedorServices {

	private final FornecedorRepository fornecedorRepository;

	@Autowired
	public FornecedorServices(FornecedorRepository fornecedorRepository) {
		this.fornecedorRepository = fornecedorRepository;
	}

	public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
		return fornecedorRepository.save(fornecedor);
	}

	public Fornecedor getFornecedorById(Long id) {
		return fornecedorRepository.findById(id).orElse(null);
	}

	public List<Fornecedor> getAllFornecedores() {
		return fornecedorRepository.findAll();
	}
	
	public void deletarFornecedores(Long id) {
		fornecedorRepository.deleteById(id);
	}
	
}