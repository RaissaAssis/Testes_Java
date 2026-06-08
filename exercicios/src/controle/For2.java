package controle;

import java.util.Scanner;

public class For2 {
	
	// Vai de 10 � 0, por�m de 2 em 2
	// Vari�vel contador
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		for(int contador = 10; contador >= 0; contador -= 2) {
			System.out.println("Contador = " + contador);
		}
		
		entrada.close();
	}

}
