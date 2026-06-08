package excecao;

public class Causa {

	public static void main(String[] args) {
		
		try {
			metodoA(null);
		} catch (Exception e) {
			if(e.getCause() != null) {
				System.out.println(e.getCause().getMessage());
			}
		}
		
		// metodoA(null);
	}
	
	static void metodoA(Aluno usuario) {
		try {
			metodoB(usuario);
		} catch (Exception cause) {
			throw new IllegalArgumentException(cause);
		}
	}
	
	static void metodoB(Aluno usuario) {
		if(usuario == null) {
			throw new NullPointerException("Aluno est� NULO");
		}
		
		System.out.println(usuario.nome);
	}
}
