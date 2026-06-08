package arrays;

import java.util.Arrays;

public class Exercicio {
	
	public static void main(String[] args) {
		
		double[] notasAlunoA = new double[4]; // Pode usar [] antes de notas ou depois tamb�m
		System.out.println(Arrays.toString(notasAlunoA));
		
		notasAlunoA[0] = 7.9;
		notasAlunoA[1] = 8;
		notasAlunoA[2] = 6.7;
		notasAlunoA[3] = 9.7;
		
		System.out.println("Notas do aluno A: " + Arrays.toString(notasAlunoA));
		System.out.println("Primeira nota do Aluno A: " + notasAlunoA[0]);
		
		double totalAlunoA = 0;
		for(int i = 0; i < notasAlunoA.length; i++) {
			totalAlunoA += notasAlunoA[i];
		}
		
		System.out.println("M�dia das notas do aluno A: " + totalAlunoA / notasAlunoA.length);
		
		final double notaArmazenada = 5.9;
		double[] notasAlunoB = { 6.9, 8.9, notaArmazenada, 10 };
		
		System.out.println("Notas do aluno B: " + Arrays.toString(notasAlunoB));
		
		double totalAlunoB = 0;
		for (int i = 0; i < notasAlunoB.length; i++) {
			totalAlunoB += notasAlunoB[i];
		}
		
		System.out.println("M�dia das notas do aluno B" + totalAlunoB / notasAlunoB.length);
	}
}
