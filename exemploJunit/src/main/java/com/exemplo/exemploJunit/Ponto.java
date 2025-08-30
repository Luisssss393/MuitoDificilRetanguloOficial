package com.exemplo.exemploJunit;

public class Ponto {
	private int x;
	private int y;
	
	public Ponto(int x, int y) {
		setX(x);
		setY(y);
	}
	
	public void setX(int x) {
		if(x < 0) {
			throw new IllegalArgumentException("Inválido zé");
		}
		this.x = x;
	}
	
	public int getX() {
		return x;
	}
	
	public void setY(int y) {
		if(y < 0) {
			throw new IllegalArgumentException("Inválido zé");
		}
		this.y = y;
	}
	
	public int getY() {
		return y;
	}
}
