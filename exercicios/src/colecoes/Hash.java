package colecoes;

import java.util.HashSet;

public class Hash {

	public static void main(String[] args) {
		
		HashSet<Usuario> usuarios = new HashSet<>();
		
		usuarios.add(new Usuario("Pedro"));
		usuarios.add(new Usuario("Claudia"));
		usuarios.add(new Usuario("Fernanda"));
		usuarios.add(new Usuario("Felipe"));
		
		boolean resultado = usuarios.contains(new Usuario("Felipe"));
		System.out.println(resultado); // Resultado � true devido ao HashSet da classe Usu�rio
		
		System.out.println(usuarios.contains(new Usuario("Renato")));
	}
}
