package controle;

public class For3 {
	
	public static void main(String[] args) {
		
		for(int i = 0; i < 10; i++) { // Quando criado dentro do la�o, s� � v�lido nele
			for(int j = 0; j < 10; j++) {
				System.out.printf("[%d %d]", i, j);
			}
			System.out.println();
		}
	}
}
