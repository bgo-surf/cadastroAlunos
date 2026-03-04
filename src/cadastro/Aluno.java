package cadastro;
					//inicio da classe
public class Aluno {
	private int id;
	private String nome;
	private int idade;
	private String curso;
				//inicio do public Aluno
public Aluno(int id, String nome, int idade, String curso) {
	this.id = id;
	this.nome = nome;
	this.idade = idade;
	this.curso = curso;
	}//fim do public Aluno	

public int getId() {return id;}
public void setId(int id) {this.id = id;}
public String getNome() {return nome;}
public void setNome(String nome) { this.nome = nome;}
public int getIdade() {return idade;}
public void setIdade(int idade) {this.idade = idade;}
public String getCurso(){return curso;}
public void setCurso(String curso) {this.curso = curso;}

@Override
public String toString() {
	return "ID: " + id + ", Nome: " + nome + ", Idade: " + idade + ", Curso: " + curso;
}

}//fim da classe Aluno
