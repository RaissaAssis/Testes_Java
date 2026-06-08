package controle;

import java.util.Scanner;

public class DoWhile {
	
	// if(...) senten�a; ou {}
	// while(...) senten�a; ou {}
	// for(...; ...; ...) senten�a; ou {}
	
	// do {} while(...);
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		String texto = "";
		
		do {
			System.out.println("Voc� precisa falar as palavras m�gicas...");
			System.out.println("Quer sair? ");
			texto = entrada.nextLine();
		} while(!texto.equalsIgnoreCase("por favor"));
		
		System.out.println("Obrigada!");
		
		entrada.close();
	}
}
