package colecoes;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {

	public static void main(String[] args) {
		
		Queue<String> fila = new LinkedList<>();
		
		// Offer e Add -> Adicionam elementos na fila
		// Diferen�a � o comportamento quando a fila est� cheia
		fila.add("Ana"); // Lan�a uma exce��o
		fila.offer("Bia"); // Retorna false
		fila.add("Carlos");
		fila.offer("Daniel");
		fila.add("Rafaela");
		fila.offer("Victor");
		
		// Peek e Element -> Obter o pr�ximo elemento da fila
		// (sem remover)
		// Diferen�a � o comportamento quando a fila est� vazia
		System.out.println(fila.peek()); // Retorna NULL
		System.out.println(fila.peek());
		System.out.println(fila.element()); // Lan�a uma exce��o
		
		// fila.size();
		// fila.clear();
		// fila.isEmpty();
		
		// Poll e Remove -> Obter o pr�ximo elemento da fila
		// (remove)
		// Diferen�a � o comportamento quando a fila est� vazia
		System.out.println(fila.poll()); // Retorna NULL
		System.out.println(fila.remove()); // Lan�a uma exce��o
		System.out.println(fila.poll());
		System.out.println(fila.poll());
		
		// fila.size();
		// fila.clear();
		// fila.isEmpty();
		// fila.contains(...);
	}
}
