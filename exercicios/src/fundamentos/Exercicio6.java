package fundamentos;

import java.util.Scanner;

public class Exercicio6 {
	
	// Criar um programa que resolve equa��es do segundo grau (ax2 + bx + c = 0) utilizando a f�rmula de Bhaskara. Use como exemplo a = 1, b = 12 e c = -13.
	//Encontre o delta
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Equa��o: ax� + bx + c = 0");
		
		System.out.print("\nInforme o valor de A: ");
		String valor1 = entrada.next();
		double valorA = Double.parseDouble(valor1);
		
		System.out.print("Informe o valor de B: ");
		String valor2 = entrada.next();
		double valorB = Double.parseDouble(valor2);
		
		System.out.print("Informe o valor de C: ");
		String valor3 = entrada.next();
		double valorC = Double.parseDouble(valor3);
		
		double calculo = Math.pow(valorB, 2);
		double delta = calculo - (4 * valorA * valorC);
		System.out.println("O valor de Delta �: " + delta);
		
		double calcDelta = Math.sqrt(delta);
		double calcSuperior1 = -valorB + calcDelta;
		double calcPositivo = calcSuperior1 / (2 * valorA);
		
		double calcSuperior2 = -valorB - calcDelta;
		double calcNegativo = calcSuperior2 / (2 * valorA);
		System.out.println("As soluc��es s�o: {" + calcPositivo + "," + calcNegativo + "}");
		
		entrada.close();
	}

}
