package com.ti2cc;

public class Principal {
	
	public static void main(String[] args) {
		
		DAO dao = new DAO();
		
		dao.conectar();

		
		//Inserir um elemento na tabela
		Aluno aluno = new Aluno(11, "pablo", "pablo",'M');
		if(dao.inserirAluno(aluno) == true) {
			System.out.println("Inserção com sucesso -> " + aluno.toString());
		}
		
		//Mostrar alunos do sexo masculino		
		System.out.println("==== Mostrar alunos do sexo masculino === ");
		Aluno[] alunos = dao.getAlunosMasculinos();
		for(int i = 0; i < alunos.length; i++) {
			System.out.println(alunos[i].toString());
		}

		//Atualizar aluno
		aluno.setSenha("nova senha");
		dao.atualizarAluno(aluno);

		//Mostrar alunos
		System.out.println("==== Mostrar alunos === ");
		alunos = dao.getAlunos();
		for(int i = 0; i < alunos.length; i++) {
			System.out.println(alunos[i].toString());
		}
		
		//Excluir aluno
		dao.excluirAluno(aluno.getCodigo());
		
		//Mostrar alunos
		alunos = dao.getAlunos();
		System.out.println("==== Mostrar alunos === ");		
		for(int i = 0; i < alunos.length; i++) {
			System.out.println(alunos[i].toString());
		}
		
		dao.close();
	}
}
