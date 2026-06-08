package fundamentos;

public class ConversaoTipoPrimitivoNumerico {
	
	public static void main(String[] args) {
		
		double a = 1; // Impl�cita
		System.out.println(a);
		
		float b = (float) 1.12345; // Expl�cita = CAST (Semelhante ao F no final)
		System.out.println(b);	   // Ciente que em convers�es pode haver perda de dados
		
		int c = 127; // N�mero m�ximo aceito pelo byte
		byte d = (byte) c; // Expl�cita (CAST)
		System.out.println(d);
		
		double e = 1.9999;
		int f = (int) e;
		System.out.println(f);
	}
}
