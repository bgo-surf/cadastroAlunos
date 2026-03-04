package cadastro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CadastroAlunos cadastro = new CadastroAlunos();
        Scanner sc = new Scanner(System.in);
        

        int opcao;

        do {
            System.out.println("\n=== MENU ALUNOS ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno");
            System.out.println("4 - Remover aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Curso: ");
                    String curso = sc.nextLine();

                    Aluno aluno = new Aluno(id, nome, idade, curso);
                    cadastro.adicionarAluno(aluno);
                    break;

                case 2:
                    cadastro.listarAlunos();
                    break;

                case 3:
                    System.out.print("ID do aluno: ");
                    int idBusca = sc.nextInt();
                    Aluno encontrado = cadastro.buscarAluno(idBusca);
                    if (encontrado != null) {
                        System.out.println("Encontrado: " + encontrado);
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("ID do aluno para remover: ");
                    int idRemove = sc.nextInt();
                    cadastro.removerAluno(idRemove);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
