package com.exemplo.exemploJunit;

public class Pessoa {
	private String nome;
	
	public Pessoa(String nome) {
		setNome(nome);
	}
	
	public void setNome(String nome) {
		if(nome.trim().isEmpty()) {
			throw new IllegalArgumentException("Nome inválido");
		}
		this.nome = nome;
	}
	
	public String getNome() {
		return nome;
	}
}
