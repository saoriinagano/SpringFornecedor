package com.saori.PrjCadFornecedor.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "tbFornecedor")
public class Fornecedor {


	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String razaoSocial;
	
	private String nomeFantasia;
	
	private String CNPJ;
	
	private String endereco;
	
	private String fone;
	
	private String email;
	
	private String inscricaoEstadual;
	
	
	public Fornecedor() {
		
	}
	
	public Fornecedor(Long id, String razaoSocial, String nomeFantasia, String CNPJ, String endereco, String fone, String email, String inscricaoEstadual) {
		this.id = id;
		this.razaoSocial = razaoSocial; 
		this.nomeFantasia = nomeFantasia;
		this.CNPJ = CNPJ;
		this.endereco = endereco;
		this.fone = fone;
		this.email = email;
		this.inscricaoEstadual = inscricaoEstadual;
	}
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getRazaoSocial() {
		return razaoSocial;
	}
	
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}
	public String getFantasia() {
		return nomeFantasia;
	}
	
	public void setFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	
	public String getCNPJ() {
		return CNPJ;
	}
	
	public void setCNPJ(String CNPJ) {
		this.CNPJ = CNPJ;
	}
	public String getEndereco() {
		return endereco;
	}
	
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	
	public String getFone() {
		return fone;
	}
	
	public void setFone(String fone) {
		this.fone = fone;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getInscrição() {
		return inscricaoEstadual;
	}
	
	public void setInscrição(String inscricaoEstadual) {
		this.inscricaoEstadual = inscricaoEstadual;
	}
	

}


