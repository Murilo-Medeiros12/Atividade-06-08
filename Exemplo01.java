package Tratamento_Exeção;

import java.util.Scanner;

public class Exemplo01 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.print("Digite um numero: ");
		b = ler.nextInt();
		try {
			c = a / b;
			System.out.println("valor de C: " + c);
		} catch (Exception erro) {
			System.out.println("Não existe divisão por zero");
		}

	}

}
