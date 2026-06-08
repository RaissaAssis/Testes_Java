package oo.composicao.desafio;

public class Item {

	// Um item pode ter 1 produto
	final int quantidade;
	final Produto produto; // Associar o produto ao item para verificar valor total
	
	Item(Produto produto, int quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}
}
