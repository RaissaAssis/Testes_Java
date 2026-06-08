package controle;

import java.util.Scanner;

public class Exercicio1 {
	
	// Recebe um n�mero e verifique se est� entre 0 e 10 e � par
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		int num = 0; // Pode criar direto no chamado
		System.out.println("Digite um n�mero: ");
		num = entrada.nextInt();
		
		if(num >= 0 && num <= 10) {
			System.out.println("O n�mero est� entre 0 e 10");
		} else {
			System.out.println("O n�mero N�O est� entre 0 e 10");
		}
		
		if(num % 2 == 0) {
			System.out.println("O n�mero � par");
		} else {
			System.out.println("O n�mero N�O � par");
		}
		
		/*if (numero >= 0 && numero <= 10) {
			if (numero % 2 == 0) {
				System.out.println("O numero " + numero + " est� entre 0 e 10 e � um par.");
			} else {
				System.out.println("O numero " + numero + " est� entre 0 e 10 mas n�o � um par.");
			}
		} else {
			System.out.println("O numero " + numero + " n�o est� entre 0 e 10.");
		} */
		
		entrada.close();		
	}
}
