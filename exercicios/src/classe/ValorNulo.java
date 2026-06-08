package classe;

public class ValorNulo {

	public static void main(String[] args) {
		
		String s1 = "";
		System.out.println(s1.concat("!!!!"));
		
		String s2 = null;  // N�o � poss�vel acessar um atributo nulo na mem�ria
//		System.out.println(s2.concat("????"));
		// N�o aponta para nenhum local de mem�ria gera erro
		
		s2 = "Teste";
		System.out.println(s2);
		
		Data d1 = Math.random() > 0.5 ? new Data() : null;
		
		if(d1 != null) {
			d1.mes = 3;
			System.out.println(d1.obterDataFormatada());
		}
		
		String s3 = Math.random() > 0.5 ? "Opa" : null;
		
		if(s3 != null) {
			System.out.println(s3.concat("????"));
		}
	}
}
