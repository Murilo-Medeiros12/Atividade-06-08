package Tratamento_Exeção;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade03 {
	public static void main(String[] args) {
		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);
		int total = 0;
		try {
			
			System.out.println("informe a quantidade de numeros somados:");
			int soma = ler.nextInt();

			for (int i = 0; i < soma; i++) {
				System.out.println("informe o " + (i + 1) + " numero: ");
				int numero = ler.nextInt();
				total += numero;
				numeros.add(numero);
			}
			System.out.println("sua lista é: " + numeros);
			System.out.println("A soma dela foi: " + total);
		} catch (Exception e) {
			System.out.println("isso não é numero inteiro");
			System.exit(0);
		}

	}
}
