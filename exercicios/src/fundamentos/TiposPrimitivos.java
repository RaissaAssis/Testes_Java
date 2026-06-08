package fundamentos;

public class TiposPrimitivos {
	
	public static void main(String[] args) {
		
		// Tipos num�ricos inteiros
		byte anosDeEmpresa = 23;
		short numerodeVoos = 542;
		int id = 56789;
		long pontosAcumulados = 2_234_845_223L; // Imprime sem os '_'
		
		// Tipos num�ricos reais
		float salario = 11_445.44f;
		double vendasAcumuladas = 2_991_797_103.01;
		
		// Tipo booleano
		boolean estaDeFerias = false; // true
				
		//Tipo caractere
//		char exemplo = '\u0010';
		char status = 'A'; // ativo
		
		// Dias de empresa
		System.out.println(anosDeEmpresa * 365);
		
		// Número de viagens
		System.out.println(numerodeVoos / 2);
		
		// Pontos por real
		System.out.println(pontosAcumulados / vendasAcumuladas);
		
		System.out.println(id + ": ganha -> " + salario);
		System.out.println("F�rias? " + estaDeFerias);
		System.out.println("Staus: " + status);
	}

}
