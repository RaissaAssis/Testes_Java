 package colecoes;

import java.util.ArrayList;
import java.util.List;

public class Lista {

	public static void main(String[] args) {
		
		List<Usuario> lista = new ArrayList<>();
		
		Usuario u1 = new Usuario("Ana");
		lista.add(u1);
		lista.add(new Usuario("Carlos"));
		lista.add(new Usuario("Lia"));
		lista.add(new Usuario("Bia"));
		lista.add(new Usuario("Manu"));
		
		System.out.println(lista.get(3)); // Acessa pelo �ndice
		
		lista.remove(1);
		System.out.println(">>>> " + lista.remove(2));
		System.out.println("Usu�rio foi exclu�do? " + lista.remove(new Usuario("Manu")));
		
		System.out.println("Tem o usu�rio? " + lista.contains(new Usuario("Carlos")));
		System.out.println("Tem? " + lista.contains(u1));
		
		for(Usuario u: lista) {
			System.out.println(u);
			System.out.println("Nome: " + u.nome);
			
			System.out.println(">>> " + u.toString());
		}
	}
}
