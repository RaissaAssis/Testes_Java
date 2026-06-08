package controle;

public class For1 {
	
	public static void main(String[] args) {
		
		int contador = 0;
		
//		while(contador <= 20) {
//			System.out.printf("i = %d\n", contador);
//			contador += 2;
//		}
		
		for(contador = 0; contador <= 20; contador += 2) {
			System.out.printf("i = %d\n", contador);
		}
		
		int x = 2;
		for(; x < 10;) {
			System.out.println("x = " + x);
			x++;
		}
		
//		for(;true;) { // for(;;) tamb�m � v�lido, por�m ambos s�o infinitos
//			System.out.println("Fim!");
//		}
	}
}
