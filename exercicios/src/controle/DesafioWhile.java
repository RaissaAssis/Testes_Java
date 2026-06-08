package controle;

import java.util.Scanner;

public class DesafioWhile {
	
	// M�dia de nota de alunos (n�o se sabe quantos)
	// Somente v�lido de 0 a 10
	// Vari�vel total armazena a soma de todas as notas
	// Contabilizar todas as notas v�lidas
	// Finalizar o programa -1

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);

		int quantidadeDeNotas = 0;
		double nota = 0;
		double total = 0;
		
		while(nota != -1) {
			System.out.print("Informe a nota ou -1 para sair: ");
			nota = entrada.nextDouble();
			
			if(nota<= 10 && nota >= 0) {
				total += nota;
				quantidadeDeNotas++;
			} else {
				System.out.println("Nota inv�lida!");
			}
		}
		
		// Calcular a m�dia
		double media = total / quantidadeDeNotas;
		System.out.println("M�dia = " + media);
		
		entrada.close();
	}
}
