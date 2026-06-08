package oo.heranca.teste;

import oo.heranca.desafio.Carro;
import oo.heranca.desafio.Fusca;
import oo.heranca.desafio.Impala;

public class CarroTeste {

	public static void main(String[] args) {
		
		Carro fusca = new Fusca();
		Impala impala = new Impala(210); // se p�r como Carro, n�o associa o Turbo
				
		System.out.println(fusca);
		System.out.println(impala);
		
		impala.ligarTurbo();
		impala.ligarAr();
		
		System.out.println(impala.velocidadeDoAr());
		
		fusca.acelerar(fusca);
		impala.acelerar(impala);
		impala.acelerar(impala);
		
		System.out.println(fusca);
		System.out.println(impala);
		
		impala.desligarAr();
		fusca.frear(fusca);
		fusca.frear(fusca);
		impala.frear(impala);
		
		System.out.println(fusca);
		System.out.println(impala);
	}
}
