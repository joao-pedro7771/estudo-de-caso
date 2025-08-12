package entities;

import java.util.ArrayList;
import java.util.List;

import exception.IntegrityException;

public class Alunos {

	private String nome;
	private String endereco;
	private Integer matricula;

	public Alunos() {

	}

	public Alunos(String nome, String endereco, Integer matricula) {
		this.nome = nome;
		this.endereco = endereco;
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public Integer getMatricula() {
		return matricula;
	}

	public static void addAlunos(Alunos aluno) {

		List<Alunos> list = new ArrayList<>();

			if (aluno.getMatricula() != null) {
				list.add(aluno);
			}else {
				throw new IntegrityException("Matricula ja cadastrada");
			}
		}

	
}
