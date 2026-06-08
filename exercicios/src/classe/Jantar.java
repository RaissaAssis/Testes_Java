package classe;

public class Jantar {
	
	// Criar e instanciar uma pessoa
	// Instanciar duas comidas e fazer com que a pessoa coma
	// Usar o New Comida() para informar os pesos
	// c1 = arroz; c2 = feij�o / p.comer = m�todo dentro da pessoa (para acrescentar o peso)
	// No console informar o peso antes e depois de comer
	
	public static void main(String[] args) {
		
		Comida c1 = new Comida("Arroz", 0.223);
		Comida c2 = new Comida("Feij�o", 0.300);
		
		Pessoa p = new Pessoa("Raissa", 70);
		
		System.out.println(p.apresentar());
		
		p.comer(c1);
		System.out.println(p.apresentar());
		
		p.comer(c2);
		System.out.println(p.apresentar());
	}

}
