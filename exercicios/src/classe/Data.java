package classe;

public class Data {
	
	int dia;
	int mes;
	int ano;

	Data() {
		//dia = 1;
		//mes = 1;
		//ano = 1970;
		this(1, 1, 1970); // Usado como m�todo
	}
	
	Data(int dia, int mes, int ano) {
		this.dia = dia; // This referencia a inst�ncia atual
		this.mes = mes;
		this.ano = ano;
	}
	
	String obterDataFormatada() {
		String formato = "%d/%d/%d"; // Vari�vel local
		return String.format(formato, dia, mes, ano);
	}
	
	void ImprimirDataFormatada() {
		System.out.println(this.obterDataFormatada());
	}
}
