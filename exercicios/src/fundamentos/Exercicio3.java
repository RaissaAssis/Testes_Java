package fundamentos;

import javax.swing.JOptionPane;

public class Exercicio3 {
	
	// Criar um programa que leia o peso e a altura do usu�rio e imprima no console o IMC
	// IMC = peso/(altura x altura)
	
	public static void main(String[] args) {
		
		String alt = JOptionPane.showInputDialog("Digite a altura (Exemplo: 1,70):");
		final double altura = Double.parseDouble(alt.replace(",", "."));
		
		String valor1 = JOptionPane.showInputDialog("Digite o peso (kg):");
		final double peso = Double.parseDouble(valor1.replace(",", "."));
		
		double resultado = peso / Math.pow(altura, altura);
		
		System.out.printf("O seu IMC �: %.2f", resultado);
	}

}
