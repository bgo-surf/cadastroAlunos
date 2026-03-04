package cadastro;
							//inicio da classe CadastroAlunos

import java.util.ArrayList;

public class CadastroAlunos {
	
	private ArrayList<Aluno> alunos = new ArrayList<>();
	
	// Inicio do metodo adicionar aluno
	public void adicionarAluno(Aluno aluno) {
		alunos.add(aluno);
		System.out.println(" Aluno cadastrado com sucesso! ");
	}//fim do metodo  adicionarAluno
	
	//Inicio do metodo removerAluno
	public void removerAluno(int id) {
		alunos.removeIf(a -> a.getId() == id);
		System.out.println(" Aluno removido (se Existia). ");
	}//fim do metodo removerAluno
	
	//Inicio do metodo buscarAluno
	public Aluno buscarAluno(int id) {
		for (Aluno a : alunos ) {
			if (a.getId() == id) {
				return a;
			}
		}
		
		return null;	
	}//Fim do metodo buscarAluno 
	
	//Inicio metodo listarAlunos
	public void listarAlunos() {
		if (alunos.isEmpty()) {
			System.out.println(" Nenhum Aluno cadastrado: ");
		}else {
			for (Aluno a : alunos) {
				System.out.println(a);
			}
			
		}
		
	}//fim do metodo listarAluno
	
	
	
	
	
	
	
	
	
	
	
	

}//fim da classe CAdastroAlunos
