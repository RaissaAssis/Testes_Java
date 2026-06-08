package oo.heranca.teste;

import oo.heranca.Heroi;
import oo.heranca.Jogador;
import oo.heranca.Monstro;

public class Jogo {

	public static void main(String[] args) {
		
		Monstro monstro = new Monstro();
		monstro.x = 10;
		monstro.y = 10;
		
		Jogador heroi = new Heroi();
		heroi.x = 10;
		heroi.y = 11;
		
		System.out.println("Vida monstro: " + monstro.vida + "%");
		System.out.println("Vida her�i: " + heroi.vida + "%");
		
		monstro.atacar(heroi);
		heroi.atacar(monstro);
		
		System.out.println("Vida monstro: " + monstro.vida + "%");
		System.out.println("Vida her�i: " + heroi.vida + "%");
	}
}
