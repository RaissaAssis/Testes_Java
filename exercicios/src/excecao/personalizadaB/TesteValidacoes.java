package excecao.personalizadaB;

import excecao.Aluno;

public class TesteValidacoes {

	public static void main(String[] args) throws StringVaziaException {
		
		try {
			Aluno aluno = new Aluno("", -7);
			Validar.usuario(aluno);
		} catch (StringVaziaException | NumeroForaIntervaloException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			Aluno aluno = new Aluno("Ana", 7);
			Validar.usuario(aluno);
			
			Validar.usuario(null);
		} catch (NumeroForaIntervaloException | IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Fim");
	}
}
