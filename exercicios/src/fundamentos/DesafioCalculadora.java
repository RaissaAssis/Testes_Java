package fundamentos;

import javax.swing.JOptionPane;

public class DesafioCalculadora {
	
	public static void main(String[] args) {
		// Ler num1
		// Ler num2
		// + - * / %
		
		String valor1 = JOptionPane.showInputDialog("Digite o primeiro n�mero:");
		double num1 = Double.parseDouble(valor1);
		String valor2 = JOptionPane.showInputDialog("Digite o segundo n�mero:");
		double num2 = Double.parseDouble(valor2);
		String operador = JOptionPane.showInputDialog("Digite a opera��o:");
		
		// L�gica
		double resultado = "+".equals(operador) ? num1 + num2 : 0;
		resultado = "-".equals(operador) ? num1 - num2 : resultado;
		resultado = "*".equals(operador) ? num1 * num2 : resultado;
		resultado = "/".equals(operador) ? num1 / num2 : resultado;
		resultado = "%".equals(operador) ? num1 % num2 : resultado; 
		
		
		System.out.println(resultado); 
		
		/*		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Informe o n�mero: ");
		double num1 = entrada.nextDouble();
		
		System.out.print("Informe o n�mero: ");
		double num2 = entrada.nextDouble();
		
		System.out.print("Informe a opera��o: ");
		String operador = entrada.next();
		
		double resultado = "+".equals(operador) ? num1 + num2 : 0;
		resultado = "-".equals(operador) ? num1 - num2 : resultado;
		resultado = "*".equals(operador) ? num1 * num2 : resultado;
		resultado = "/".equals(operador) ? num1 / num2 : resultado;
		resultado = "%".equals(operador) ? num1 % num2 : resultado;
		
		System.out.printf("%.2f %s %.2f = %.2f", num1, operador, num2, resultado);
		
		entrada.close();*/
		
	}
}
