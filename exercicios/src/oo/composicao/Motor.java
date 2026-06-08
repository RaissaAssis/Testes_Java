package oo.composicao;

public class Motor {

	final Carro carro;
	boolean ligado = false;
	double fatorInjecao = 1;
	
	Motor(Carro carro) { // Motor tem um carro
		this.carro = carro;
	}
	
	int giros() { // M�todo
		if(!ligado) {
			return 0;
		} else {
			return (int) Math.round(fatorInjecao * 3000);
		}
	}
}
