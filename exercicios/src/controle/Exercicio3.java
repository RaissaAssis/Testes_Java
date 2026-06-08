package controle;

import javax.swing.JOptionPane;

public class Exercicio3 {

	// Recebe duas notas parciais, calcula a m�dia
	// >= 7.0 = "Aprovado" | < 7.0 && > 4.0 = "Recupera��o" | Restante = "Reprovado"
	
	public static void main(String[] args) {
		
		String valor1 = JOptionPane.showInputDialog("Informe a primeira nota:");
		double nota1 = Double.parseDouble(valor1);
		
		String valor2 = JOptionPane.showInputDialog("Informa a segunda nota:");
		double nota2 = Double.parseDouble(valor2);
		
		double media = (nota1 + nota2) / 2;
		
		System.out.println("A m�dia �: " + media);
		
		if(media >= 7) {
			System.out.println("Sua m�dia foi " + media + ". Voc� est� Aprovado.");
		} else if(media >= 4) {
			System.out.println("Sua m�dia foi " + media + ". Voc� est� de Recupera��o.");
		} else {
			System.out.println("Sua m�dia foi " + media + ". Voc� est� Reprovado.");
		}
	}
}

	