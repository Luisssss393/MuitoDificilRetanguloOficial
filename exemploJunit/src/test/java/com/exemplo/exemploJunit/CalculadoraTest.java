package com.exemplo.exemploJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculadoraTest {

	@Test
	void test() {
		int a = 10;
		int b = 20;
		int esperado = 30;
		
		int resultado = Calculadora.somar(a, b);
		
		assertEquals(esperado, resultado);
	}

}
