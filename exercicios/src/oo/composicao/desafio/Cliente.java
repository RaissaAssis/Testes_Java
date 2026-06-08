package oo.composicao.desafio;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

	// Um cliente ter� uma lista de compras
	// Criar m�todo com valor total da compra obterValorTotal()
	final String nome;
	final List<Compra> compras = new ArrayList<>();
	
	Cliente(String nome) {
		this.nome = nome;
	}
	
	void adicionarCompra(Compra compra) {
		this.compras.add(compra);
	}
	
	double obterValotTotal() {
		double total = 0;
		
		for(Compra compra: compras) {
			total += compra.obterValorTotal();
		}
		
		return total;
	}
}
