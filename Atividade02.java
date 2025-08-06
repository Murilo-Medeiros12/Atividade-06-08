package Tratamento_Exeção;

import java.util.Scanner;

public class Atividade02 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double x =0 ;
		try {
		System.out.println("Digite uma nota: ");
		x = ler.nextDouble();
		}catch(Exception e) {
			System.out.println("Informe um numero");
			System.exit (0);
		}

		if (x < 6 && x >= 4)
			System.out.println("Exame");
		else
			System.out.println("Reprovado");
		ler.close();

	}

}
