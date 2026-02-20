package view;

import java.util.Scanner;
import controller.SomaSemOperacao;

public class Principal {

	public static void main(String[] args) {
		SomaSemOperacao soma = new SomaSemOperacao();
		Scanner leia = new Scanner(System.in);
		
        String verde = "\u001B[32m";
        String reset = "\u001B[0m";
		
		double n1, n2;
		
		System.out.println("Digite o 1º número: ");
		n1 = leia.nextDouble();		
		
		System.out.println("Digite o 2º número: ");
		n2 = leia.nextDouble();		
		
		double res = soma.somaValores(n1, n2);
		
		System.out.printf("A soma de %.1f e %.1f é: %s%.1f%s%n", n1, n2, verde, res, reset);
		
		leia.close();
	}

}