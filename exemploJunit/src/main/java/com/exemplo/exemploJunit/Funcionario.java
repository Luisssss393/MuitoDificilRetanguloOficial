package com.exemplo.exemploJunit;

public class Funcionario {
	
    private static final double FAIXA_1_LIMITE_SUP = 1903.98;
    private static final double FAIXA_2_LIMITE_INF = 1903.99;
    private static final double FAIXA_2_LIMITE_SUP = 2826.65;
    private static final double FAIXA_3_LIMITE_INF = 2826.66;
    private static final double FAIXA_3_LIMITE_SUP = 3751.05;
    private static final double FAIXA_4_LIMITE_INF = 3751.06;
    private static final double FAIXA_4_LIMITE_SUP = 4664.68;
    private static final double FAIXA_5_LIMITE_INF = 4664.69;
    private static final double ALIQUOTA_FAIXA_2 = 0.075;
    private static final double ALIQUOTA_FAIXA_3 = 0.15;
    private static final double ALIQUOTA_FAIXA_4 = 0.225;
    private static final double ALIQUOTA_FAIXA_5 = 0.275;
	private String nome;
	private double salario;
	
	public Funcionario (String nome, double salario) {
		setNome(nome);
		setSalario(salario);
	}
	
	public String identificaFaixaIRPF() {
		if(salario <= FAIXA_1_LIMITE_SUP) {
			return ("Faixa 1 - (Isento)");
		} if(salario >= FAIXA_2_LIMITE_INF && salario <= FAIXA_2_LIMITE_SUP){
			return ("Faixa 2");
		} if(salario >= FAIXA_3_LIMITE_INF && salario <= FAIXA_3_LIMITE_SUP) {
			return ("Faixa 3");
		} if(salario >= FAIXA_4_LIMITE_INF && salario <= FAIXA_4_LIMITE_SUP) {
			return ("Faixa 4");
		} if(salario >= FAIXA_5_LIMITE_INF) {
			return ("Faixa 5");
		}
			return ("Erro");
	}
	
	
	public double calculaIRPF() {
		double imposto = 0;
		if(salario <= FAIXA_1_LIMITE_SUP) {
			return imposto;
		} if(salario >= FAIXA_2_LIMITE_INF && salario <= FAIXA_2_LIMITE_SUP){
			return imposto = (salario * ALIQUOTA_FAIXA_2) - 158.4;
		} if(salario >= FAIXA_3_LIMITE_INF && salario <= FAIXA_3_LIMITE_SUP) {
			return imposto = (salario * ALIQUOTA_FAIXA_3) - 370.4;
		} if(salario >= FAIXA_4_LIMITE_INF && salario <= FAIXA_4_LIMITE_SUP) {
			return imposto = (salario * ALIQUOTA_FAIXA_4) - 651.73;
		} if(salario >= FAIXA_5_LIMITE_INF) {
			return imposto = (salario * ALIQUOTA_FAIXA_5) - 884.96;
			}
		return 0;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public double getSalario() {
		return salario;
	}
}
