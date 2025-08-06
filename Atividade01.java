package Tratamento_Exeção;

import java.util.ArrayList;

public class Atividade01 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();

		nomes.add("Alice");
		nomes.add("Bob");
		nomes.add("Charlie");
		try {
			System.out.println("Nomes: " + nomes.get(5));
		} catch (Exception e) {
			System.out.println("Não existe nome nesta possição");
		}
	}

}
