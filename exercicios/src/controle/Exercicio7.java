package controle;

import java.util.Scanner;

public class Exercicio7 {

	// Enquanto estiver recebendo n�meros positivos, imprime a soma dos n�meros inseridos
	// Quando receber n�mero negativo, encerra o programa
	// Usar while
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		int somadorDeNumeros = 0;
		int numero = 1;
		
		while (numero > 0) {
			System.out.println("Digite um n�mero inteiro (zero ou negativo para sair): ");
			numero = entrada.nextInt();
			if (numero > 0) {
				somadorDeNumeros += numero; // Igual a somadorDeNumeros = somadorDeNumeros + numero;
				System.out.printf("\nSoma at� o momento: %d\n", somadorDeNumeros);
			}
		}
		
		entrada.close();
	}

}