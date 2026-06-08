package fundamentos;

import javax.swing.JOptionPane;

public class Exercicio1 {
	
	// Criar um programa que leia a temperatura em Fahrenheit e converta para Celsius
	// (�F - 32) x 5/9 = �C
	
	public static void main(String[] args) {
		
		final int AJUSTE = 32;
		final double FATOR = 5.0 / 9.0;
		
		String temp = JOptionPane.showInputDialog("Digite a temperatura em Fahrenheit:");
		double fahrenheit = Double.parseDouble(temp.replace(",", "."));
		
		double calculo = (fahrenheit - AJUSTE) * FATOR;
		
		System.out.println("A temperatura em Celsius: " + calculo + "ºC");
	}
}
