package oo.heranca.desafio;

public class Carro {

	public final int VELOCIDADE_MAXIMA;
	protected int velocidadeAtual;
	private int delta = 5;
	
	protected Carro(int velocidadeMaxima) {
		VELOCIDADE_MAXIMA = velocidadeMaxima;
	}
	
	public void acelerar(Carro carro) {
		if(velocidadeAtual + getDelta() > VELOCIDADE_MAXIMA) {
			velocidadeAtual = VELOCIDADE_MAXIMA;
		} else {
			velocidadeAtual += getDelta();
		}
	}
	
	public void frear(Carro carro) {
		if(velocidadeAtual > 0) {
			velocidadeAtual -= delta;
		} else {
			velocidadeAtual = 0;
			System.out.print("N�o � poss�vel frear! ");
		}
	}
	
	public String toString() {
		return "Velocidade atual � " + velocidadeAtual + "km/h";
	}

	public int getDelta() {
		return delta;
	}

	public void setDelta(int delta) {
		this.delta = delta;
	}
	
}
