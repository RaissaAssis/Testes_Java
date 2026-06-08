package fundamentos.operadores;

public class DesafioLogicos {
	
	public static void main(String[] args) {
		
		// Trabalho na ter�a (V ou F)
		// Trabalho na quinta (V ou F)
		//1 V TV 32, 2V 50
		//Independente da TV, ter� sorvete
		
		boolean trabalho1 = false;
		boolean trabalho2 = true;
		
		boolean comprouTv50 = trabalho1 && trabalho2;
		boolean comprouTv32 = trabalho1 ^ trabalho2;
		boolean comprouSorvete = trabalho1 || trabalho2;
		
		System.out.println("Comprou TV 50? " + comprouTv50);
		System.out.println("Comprou TV 32? " + comprouTv32);
		System.out.println("Comprou sorvete? " + comprouSorvete);
		System.out.println("Mais saud�vel? " + !comprouSorvete);
	}

}
