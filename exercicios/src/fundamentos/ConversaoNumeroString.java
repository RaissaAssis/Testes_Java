package fundamentos;

public class ConversaoNumeroString {
	
	public static void main(String[] args) {
		
		Integer num1 = 10000;
		System.out.println(num1.toString().length()); // Transforma em String primeiro
		
		int num2 = 100000;
		System.out.println(Integer.toString(num2).length()); // Usa objeto ao inv�s de tipo primitivo
		
		System.out.println(("" + num2).length()); // Menos usado
		System.out.println(("" + num1)); // Menos usado
	}

}
