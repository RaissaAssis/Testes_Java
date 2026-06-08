package controle;

import java.util.Scanner;

public class Exercicio2 {

	// Informa se o ano atual � ou n�o bissexto
	
	public static void main(String[] args) {
		// � divis�vel por 4, mas n�o � divis�vel por 100
		// � divis�vel por 4, por 100 e por 400
		
		Scanner entrada = new Scanner(System.in);

		System.out.println("Informe o ano: ");
		int ano = entrada.nextInt();
		
		boolean bissexto = ano % 4 == 0 && ((ano % 100) != 0 || ano % 400 == 0);
		if(bissexto == true) {
			System.out.println("O ano � bissexto.");
		} else {
			System.out.println("O ano n�o � bissexto.");
		}
		
		entrada.close();
	}

}
