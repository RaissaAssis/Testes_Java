package oo.composicao.desafio;

public class Sistema {

	public static void main(String[] args) {
		
		Compra compra1 = new Compra();
		compra1.adicionarItem("Caneta", 9.50, 10);
		compra1.adicionarItem(new Produto("Notebook", 1600), 1);
		
		Compra compra2 = new Compra();
		compra2.adicionarItem("Caderno", 10, 3);
		compra2.adicionarItem(new Produto("Impressora", 980.10), 1);
		
		Cliente cliente1 = new Cliente("Victor Minami");
		cliente1.adicionarCompra(compra1);
		cliente1.compras.add(compra2);
		
		System.out.println("Valor total da compra: R$" + cliente1.obterValotTotal());
	}
}
