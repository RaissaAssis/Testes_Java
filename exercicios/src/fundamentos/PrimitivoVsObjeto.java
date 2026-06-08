package fundamentos;

public class PrimitivoVsObjeto {
	
	public static void main(String[] args) {
		
		String s = "texto";
		s = s.toUpperCase();
		System.out.print(s);
		System.out.println();
		
		// Wrappers s�o a vers�o objeto dos tipos primitivos
		int a = 123;
		System.out.println(a);
	}

}
