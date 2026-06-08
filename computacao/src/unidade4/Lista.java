package unidade4;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Lista {

	public static void main(String[] args) {
		LinkedList<Integer> lista = new LinkedList<>();
		lista.add(1);
		lista.add(2);
		lista.add(3);
		lista.add(4);
		lista.add(5);
		
		Stack<Integer> pilha = new Stack<>();
		while (!lista.isEmpty()) {
			pilha.push(lista.removeFirst());
		}
		
		Queue<Integer> fila = new LinkedList<>();
		while (!pilha.isEmpty()) {
			fila.add(pilha.pop());
		}
		
		lista.add(6);
		lista.add(7);
		lista.add(8);
		lista.add(9);
		lista.add(10);
		
		while (!lista.isEmpty()) {
			pilha.push(lista.removeFirst());
		}
		
		while (!pilha.isEmpty()) {
			fila.add(pilha.pop());
		}
		
		System.out.println(fila);
	}
}
