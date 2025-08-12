package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Alunos;

public class Teste {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String resp = null;

			List<Alunos> alunos =  new ArrayList<>(); 
 			
			do {

				Alunos aluno = new Alunos();
				
				System.out.print("Nome do aluno: ");
				String nome = sc.nextLine();

				System.out.print("Endereço do aluno: ");
				String endereco = sc.nextLine();

				System.out.print("Numéro de matrícula: ");
				int matricula = sc.nextInt();
				sc.nextLine();

				aluno.addAlunos(new Alunos(nome, endereco, matricula));

				System.out.println("Adicionado com sucesso!");

				System.out.print("Deseja Continuar? [S/N]");
				sc.nextLine();
			} while (resp != "N");
		

	}
}
