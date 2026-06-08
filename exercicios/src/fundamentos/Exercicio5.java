package fundamentos;

import javax.swing.JOptionPane;

public class Exercicio5 {
	
	// Criar um programa que leia o valor da base e da altura de um tri�ngulo e calcule a �rea
	
	public static void main(String[] args) {

		
		String valor1 = JOptionPane.showInputDialog("Digite o valor da base do tri�ngulo em cm:");
		double base = Double.parseDouble(valor1.replace(",", "."));
		
		String valor2 = JOptionPane.showInputDialog("Digite o valor da altura do tri�ngulo em cm:");
		double altura = Double.parseDouble(valor2.replace(",", "."));
		
		double calculo = (base * altura) / 2;
		
		System.out.println("A �rea do tri�ngulo � igual a: " + calculo + " cm�");
	}

}
