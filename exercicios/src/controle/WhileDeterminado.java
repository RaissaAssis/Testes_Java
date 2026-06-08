package controle;

public class WhileDeterminado {
	
	public static void main(String[] args) {
		
		int contador = 1; // Em qual n�mero o contador iniciar�
		
		while(contador <= 10) {
			System.out.printf("i = %d\n", contador);
			contador++;
//			contador += 2; (Pula 1 n�mero, mas ainda mostra 10 n�meros 1| 3| 5| 7...)
		}		
	}
}
