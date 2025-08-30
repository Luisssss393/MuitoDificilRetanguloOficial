package com.exemplo.exemploJunit;

public class App2 {

	public static void main(String[] args) {
		int valor = 42;
		System.out.println(valor);
		incrementar(valor);
		System.out.println(valor);
		
	}
	
	public static void incrementar(int valor) {
		 valor += 10;
	}

}
