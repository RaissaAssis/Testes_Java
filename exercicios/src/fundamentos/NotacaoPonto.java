package fundamentos;

public class NotacaoPonto {
	
	public static void main(String[] args) {
		
		String s = "Bom dia !";
		s = s.toUpperCase();
		s = s.replace("!", "Senhora");
		s = s.concat("!!!");
		
		System.out.println(s);
		
		String x = "Leo".toUpperCase();
		System.out.println(x);
		
		//String y = "Bom dia, X!".replace("X", "Jhonny");
		String y = "Bom dia, X!"
				.replace("X", "Jhonny")
				.toUpperCase()
				.concat("!!!");
		//String y = "Bom dia, X!".replace("X", "Jhonny").toUpperCase().concat("!!!");
		System.out.println(y);
		
		//Tipos primitivos n�o tem o operador "."
		
	}

}
