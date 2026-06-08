package colecoes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {

	public static void main(String[] args) {
		
		Deque<String> livros = new ArrayDeque<>();
		
		livros.add("O Pequeno Pr�ncipe");
		livros.push("O Inferno de Dante");
		livros.push("Shadowhunter");
		
		int contador = 1;
		for(String livro: livros) {
			System.out.println((contador) + " - " + livro);
			contador ++;
		}
		
		System.out.println(livros.peek());
		System.out.println(livros.peek());
		System.out.println(livros.element());
		
		System.out.println(">>>");
		
		System.out.println(livros.pop());
		System.out.println(livros.poll());
		System.out.println(livros.remove());
		System.out.println(livros.poll());
		
		// livros.size();
		// livros.clear();
		// livros.contains();
		// livros.isEmpty();
		
		for(String livro: livros) {
			int i = 0;
			System.out.println(i + 1 + livro);
		}
	}
}
