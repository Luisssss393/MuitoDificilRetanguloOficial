package com.exemplo.exemploJunit;

public class App3 {

	public static void main(String[] args) {
		Pessoa p = new Pessoa("Edenilson"); 
		Veiculo v = new Veiculo("Mercedes", "Lamborguini", "Gallardo", p);
		
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		System.out.println("Tipo: " + v.getTipo());
		System.out.println("Nome do motorista: " + v.getMotorista().getNome());
	}
}
