package com.exemplo.exemploJunit;

import javax.swing.JOptionPane;

public class App 
{
    public static void main( String[] args )
    {
    	String nome = JOptionPane.showInputDialog("Digite o nome do funcionário: ");
    	double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o salário: "));
    	
    	Funcionario f = new Funcionario(nome,salario);
    	
    	JOptionPane.showMessageDialog(null, "Nome do funcionário: " + f.getNome());
    	JOptionPane.showMessageDialog(null, "Salário do funcionário: " + f.getSalario());
    	JOptionPane.showMessageDialog(null, "O funcionário se encontra na seguinte faixa: " +  f.identificaFaixaIRPF());
    	JOptionPane.showMessageDialog(null, "O funcionário deve pagar " + f.calculaIRPF() + " reais de IRPF");
    }
}
