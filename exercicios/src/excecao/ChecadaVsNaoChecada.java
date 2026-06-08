package excecao;

public class ChecadaVsNaoChecada {

	public static void main(String[] args) {
		
		try {
			geraErro1();
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());;
		}
		try {
			geraErro2();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		geraErro3(); 
		
		System.out.println("Fim :D");
	}
	
	// Exce��o N�O checada/ N�O verificada
	static void geraErro1() {
		throw new RuntimeException("Ocorreu um erro #01!");
	}
	
	// Exce��o checada/ verificada
	static void geraErro2() throws Exception {
		throw new Exception("Ocorreu um erro #02!");
	}
	
	static void geraErro3() {
		try {
			throw new Exception("Ocorreu um erro #03");
		} catch (Exception e) {
			System.out.println("Erro 003");
		}
	}
}
