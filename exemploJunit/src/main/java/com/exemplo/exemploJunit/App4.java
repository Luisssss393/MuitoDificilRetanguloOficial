package com.exemplo.exemploJunit;

import java.util.Scanner;

public class App4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Ponto p1 = new Ponto(0, 0);
		Ponto p2 = new Ponto(0, 0);
		System.out.println("Informe o ponto x1: " );
		p1.setX(teclado.nextInt());
		
		System.out.println("Informe o ponto y1: ");
		p1.setY(teclado.nextInt());
		
		System.out.println("Informe o ponto x2: " );
		p2.setX(teclado.nextInt());
		
		System.out.println("Informe o ponto y2: ");
		p2.setY(teclado.nextInt());
		
		System.out.println("O retângulo é formado então pelas seguintes coordenadas: ");
		System.out.println("Ponto superior esquerdo: " + p1.getX() + " , " + p1.getY() );
		System.out.println("Ponto superior direito: " + p2.getX() + " , " + p1.getY());
		System.out.println("Ponto inferior esquerdo: " + p1.getX() + " , " + p2.getY());
		System.out.println("Ponto inferior direito : " + p2.getX() + ", " + p2.getY());
		
		Retangulo ret = new Retangulo(p1.getX(), p1.getY(), p2.getX(), p2.getY());
		
		System.out.println("A área do retângulo é: " + );
		
		teclado.close();
	}

}
