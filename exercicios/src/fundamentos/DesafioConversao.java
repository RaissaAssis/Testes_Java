package fundamentos;

import java.util.Scanner;

public class DesafioConversao {
	
	public static void main(String[] args) {
		/* Usar Scanner
		 * 3 String com �ltimos sal�rios de um funcion�rio (nextLine)
		 * Calcular a m�dia, podendo usar v�rgula ou ponto quando inserido
		 */
		Scanner entrada = new Scanner(System.in);
				
		System.out.print("Informe o primeiro sal�rio: ");
		String valor1 = entrada.nextLine().replace(",", ".");
		
		System.out.print("Informe o segundo sal�rio: ");
		String valor2 = entrada.nextLine().replace(",", ".");
		
		System.out.print("Informe o terceiro sal�rio: ");
		String valor3 = entrada.nextLine().replace(",", ".");
		
//		System.out.println(valor1 + valor2 + valor3);
		
		double num1 = Double.parseDouble(valor1);
		double num2 = Double.parseDouble(valor2);
		double num3 = Double.parseDouble(valor3);
		
		double soma = num1 + num2 + num3;
		
		System.out.println("A soma dos sal�rios �: " + soma);
		System.out.println("\nA média dos sal�rios �: " + soma / 3);
		
		entrada.close();
	}
}
