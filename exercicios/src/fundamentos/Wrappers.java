package fundamentos;

//import java.util.Scanner;

public class Wrappers {
	
	public static void main(String[] args) {
		
//		Scanner entrada = new Scanner(System.in);
		
		//byte
		Byte b = 100;
		Short s = 1000;
//		Integer i = Integer.parseInt("10000");
//		Integer i = Integer.parseInt(entrada.next());
		Integer i = 10000; // int
		Long l = 100000L; // Precisa do L para conseguir converter
		
		System.out.println(b.byteValue());
		System.out.println(s.toString());
		System.out.println(i * 3);
		System.out.println(l / 3);
		
		Float f = 123.10F; // Precisa do F para conseguir converter
		System.out.println(f);
		
		Double d = 1234.5678;
		System.out.println(d);
		
		Boolean bo = Boolean.parseBoolean("true");
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase()); // Transforma em String
		System.out.println(("" + bo).toUpperCase()); // Concatena, tornando uma String
		
		Character c = '#'; // char
		System.out.println(c.toString());
		System.out.println(c + "...");
		
//		entrada.close();
	}

}
