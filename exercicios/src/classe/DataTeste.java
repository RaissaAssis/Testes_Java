package classe;

public class DataTeste {
	
	public static void main(String[] args) {
		
		Data d1 = new Data(12, 4, 2003);
		
		var d2 = new Data();
		d2.dia = 6;
		d2.mes = 2;
		d2.ano = 2002;
		
		var d3 = new Data();
		
		System.out.println(d1.obterDataFormatada());
		System.out.println(d2.obterDataFormatada());
		System.out.println(d3.obterDataFormatada());
	}
}
