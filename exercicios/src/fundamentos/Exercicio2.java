package fundamentos;

import javax.swing.JOptionPane;

public class Exercicio2 {
	
	// Criar um programa que leia a temperatura em Celsius e converta para Fahrenheit
	// �C/5 = (�F - 32)/9
	
	public static void main(String[] args) {
		
		String temp = JOptionPane.showInputDialog("Digite a temperatura em Celsius:");
		double celsius = Double.parseDouble(temp.replace(",", "."));
		
		final double MULT1 = celsius * 9;
		final double MULT2 = 5 * -32;
		final double CALC = MULT1 - MULT2;
		
		double resultado = CALC / 5;
		
		System.out.println("A temperatura em Celsius � " + resultado + "�F");
	}

}
