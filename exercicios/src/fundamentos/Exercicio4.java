package fundamentos;

import javax.swing.JOptionPane;

public class Exercicio4 {
	
	// Criar um programa que leia um valor e apresente os resultados ao quadrado e ao cubo do valor
	
	public static void main(String[] args) {
		
		String valor1 = JOptionPane.showInputDialog("Digite um valor:");
		double valor = Double.parseDouble(valor1.replace(",", "."));
		
		double calc1 = Math.pow(valor, 2);
		double calc2 = Math.pow(valor, 3);
		
		System.out.println("Valor ao quadrado: " + calc1 + "\nValor ao cubo: " + calc2);
	}

}
