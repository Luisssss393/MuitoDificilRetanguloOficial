package com.exemplo.exemploJunit;

public class Veiculo {
	private String marca;
	private String modelo;
	private String tipo;
	private Pessoa motorista;
	
	public Veiculo(String tipo, String marca, String modelo, Pessoa motorista){
		setTipo(tipo);
		setMarca(marca);
		setModelo(modelo);
		setMotorista(motorista);
	}
	
	public Pessoa getMotorista() {
		return motorista;
	}
	public void setMotorista(Pessoa motorista) {
		this.motorista = motorista;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getMarca() {
		return marca;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getTipo() {
		return tipo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getModelo() {
		return modelo;
	}
}
