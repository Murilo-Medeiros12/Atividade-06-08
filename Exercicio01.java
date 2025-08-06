package Tratamento_Exeção;

import java.util.Scanner;

public class Exercicio01 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int a = 0, b = 0;
		
		try {
			System.out.print("Informe o primeiro valor: ");
			a = ler.nextInt();
			System.out.print("Informe o segundo valor: ");
			b = ler.nextInt();
		} catch (Exception erro) {
			System.out.println("Informe um valor do tipo inteiro");
			System.exit(0);
		}
		System.out.println("resultados");
		System.out.println("soma: " + (a + b));
		System.out.println("Subtração: " + (a - b));
		System.out.println("Multiplicação: " + (a * b));
		try {
			System.out.println("Divisão inteira: " + (a % b));
			System.out.println("Divisão exata: " + ((double) a / b));
		} catch (Exception erro) {
			System.out.println("impossivel dividir por zero");
		}
		ler.close();
	}
}
