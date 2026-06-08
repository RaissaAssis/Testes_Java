package lambdas;

@FunctionalInterface // For�a a ter um �nico m�todo abstrato
public interface Calculo {

	double executar(double a, double b);
	
	default String legal() {
		return "legal";
	}
	
	static String muitoLegal() {
		return "muito legal";
	}
}
