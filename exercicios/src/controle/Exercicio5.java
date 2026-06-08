package controle;

import java.util.Scanner;

public class Exercicio5 {

	// Refatorar o Exerc�cio4, usando a estrutura switch
	
	public static void main(String[] args) {
		
		int contadorDeDivisores = 0;
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite um n�mero:");
		int numero = entrada.nextInt();
		
		for(int i = 2; i < numero; i++) {
			if(numero % i == 0) {
				contadorDeDivisores++;
			}
		}
		
		switch (contadorDeDivisores) {
		case 0:
			System.out.println("O n�mero " + numero + " � um n�mero primo.");
			break;
			
		default:
			System.out.println("O n�mero " + numero + " n�o � um n�mero primo.");
		}
		
		entrada.close();	
	}
}