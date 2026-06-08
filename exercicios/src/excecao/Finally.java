package excecao;

import javax.swing.JOptionPane;

public class Finally {

	public static void main(String[] args) {
		
			int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um n�mero: "));
			
			try {
				System.out.println("7 / " + num + " = "
						+ 7 / num);
				
			} catch (Exception e) {
				System.out.println("ERRO: 7 / " + num + " = "
			+ e.getMessage());
			} finally {
				System.out.println("Finalmente...");
			}
			
			try {
				System.out.println("7 / " + num + " = "
						+ 7 / num);
				
			} finally {
				System.out.println("Finalmente...");
			}
			
		System.out.println("Fim");
	}
}
