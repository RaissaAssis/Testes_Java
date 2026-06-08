package fundamentos.operadores;

public class DesafioAritmeticos {
	
	public static void main(String[] args) {
		
		/*int a = 3 * 4 - 10;
		int b = (int) Math.pow(a, 3); //ou double b = Math.pow(a,3); Pot�ncia ^3
		
		System.out.println(b); 
		int var10 = 6 * (3 + 2);
		int var11 = (int) Math.pow(var10, 2);
		int res1 = var11 / (3 * 2);
		
		int var20 = (1 - 5);
		int var21 = (2 - 7);
		int var2 = var20 * var21 / 2;
		int res2 = (int) Math.pow(var2, 2);
		
		int calc1 = res1 - res2;
		
		int calc2 = (int) Math.pow(calc1, 3);
		int var3 = (int) Math.pow(10, 3);
		
		int resultado = calc2 / var3;
		System.out.println("O resultado � " + resultado);*/
		
		double numA = Math.pow(6 *(3 + 2), 2);
		double denA = 3 * 2;
		
		double numB = (1 - 5) * (2 - 7);
		double denB = 2;
		
		double superiorA = numA / denA;
		double superiorB = Math.pow(numB / denB, 2);
		
		double supeior = Math.pow(superiorA - superiorB, 3);
		double inferior = Math.pow(10, 3);
		
		double resultado = supeior / inferior;
		
		System.out.println("O resultado � " + resultado);
	}

}
