package controle;

import java.util.Random;

import java.util.Scanner;

public class Exercicio6 {

	// Jogo da adivinha��o
	
	// Tenta adivinhar um n�mero entre 0 - 100
	// Armazena um n�mero aleat�rio em uma vari�vel.
	// Jogador tem 10 tentativas para adivinhar o n�mero
	// Ao final de cada tentativa, imprimir as tentativas restantes
	// Dizer se o n�mero � maior ou menor do que o n�mero armazenado
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		int continuar;
		int numeroSorteado;
		int tentativas;
		int numero;
		
		do {
			System.out.println("Sorteando n�mero entre 0 e 100...\n");
			Random numeroAleatorio = new Random();
			numeroSorteado = numeroAleatorio.nextInt(101);
			
			System.out.println("Come�ou o jogo! ");
			tentativas = 0;
			
			do {
				tentativas++;
				System.out.printf("\nTentativa %d: ", tentativas);
				numero = entrada.nextInt();
				
				if(numero > numeroSorteado) {
					System.out.printf("\nO n�mero sorteado � menor que %d", numero);
				}else if(numero < numeroSorteado) {
					System.out.printf("\nO n�mero sorteado � maior que %d", numero);	
				} else {
					System.out.printf("\nParab�ns! Voc� acertou o n�mero em %d tentativas!", tentativas);
				}
			} while (numero != numeroSorteado && tentativas < 10);
			System.out.println("\nDigite 0 para sair, ou qualquer outro n�mero para continuar: ");
			continuar = entrada.nextInt();
		} while (continuar != 0);
		
		entrada.close();
	}
}