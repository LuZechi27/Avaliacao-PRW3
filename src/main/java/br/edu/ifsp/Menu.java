package br.edu.ifsp;

import br.edu.ifsp.model.Aluno;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Menu {

    public static void start(Scanner s) {

        AlunoRepository repo = new AlunoRepository();

        int option;
        do {
            printMenu();
            option = s.nextInt();

            switch (option) {
                case 1 -> registerStudent(s, repo);
                case 2 -> deleteStudent(s, repo);
                case 3 -> updateStudent(s, repo);
                case 4 -> findStudentByName(s, repo);
                case 5 -> listStudentsWithApprovalStatus(s, repo);
                case 6 -> System.out.println("Saindo...");
                default -> {
                    System.out.println("Opção inválida.");
                    pressToContinue(s);
                }
            }
        } while (option != 6);

        repo.close();
    }

    private static void printMenu() {
        System.out.println("""
             ** CADASTRO DE ALUNOS **
             
             1 - Cadastrar aluno
             2 - Excluir aluno
             3 - Alterar aluno
             4 - Buscar aluno pelo nome
             5 - Listar alunos (com status de aprovação
             6 - FIM
             
             Digite a opção desejada:\s""");
    }

    private static void registerStudent(Scanner scanner, AlunoRepository repo) {
        if (scanner.hasNextLine()) scanner.nextLine();

        System.out.println("CADASTRO DE ALUNO:");

        System.out.print("Digite o nome: ");
        String name = scanner.nextLine().trim();

        System.out.print("Digite o RA: ");
        String ra = scanner.nextLine().trim();

        System.out.print("Digite o email: ");
        String email = scanner.nextLine().trim();

        BigDecimal[] scores = new BigDecimal[3];
        for (int i = 0; i < 3; i++) {
            System.out.printf("Digite a nota %d: ", i + 1);
            scores[i] = scanner.nextBigDecimal();
        }
        repo.persist(new Aluno(name, ra, email, scores[0], scores[1], scores[2]));
        pressToContinue(scanner);
    }

    private static void deleteStudent(Scanner scanner, AlunoRepository repo) {
        if (scanner.hasNextLine()) scanner.nextLine();

        System.out.println("EXCLUIR ALUNO:");

        System.out.println("Digite o nome:");
        String name = scanner.nextLine().trim();
        repo.remove(name);
        pressToContinue(scanner);
    }

    private static void updateStudent(Scanner scanner, AlunoRepository repo) {
        if (scanner.hasNextLine()) scanner.nextLine();

        System.out.println("ALTERAR ALUNO:");

        System.out.println("Digite o nome:");
        String name = scanner.nextLine().trim();
        Optional<Aluno> aluno = repo.findByName(name);

        if (aluno.isEmpty()) {
            System.out.println("O aluno não existe.");
            return;
        }
        Aluno a = aluno.get();
        System.out.println("Dados do aluno: " + a);

        System.out.println("NOVOS DADOS:");
        repo.update(scanner, a);
        pressToContinue(scanner);
    }

    private static void findStudentByName(Scanner scanner, AlunoRepository repo) {
        if (scanner.hasNextLine()) scanner.nextLine();

        System.out.println("CONSULTAR ALUNO:");
        System.out.println("Digite o nome:");
        String name = scanner.nextLine().trim();
        Optional<Aluno> aluno = repo.findByName(name);

        if (aluno.isEmpty()) {
            System.out.println("O aluno não existe.");
            return;
        }
        Aluno a = aluno.get();
        System.out.println("Dados do aluno: " + a);
        pressToContinue(scanner);
    }

    private static void listStudentsWithApprovalStatus(Scanner scanner, AlunoRepository repo) {
        List<Aluno> students = repo.getAll();

        if (students.isEmpty()) {
            System.out.println("Não há alunos cadastrados.\n");
            pressToContinue(scanner);
            return;
        }

        System.out.println("Listando alunos:\n");
        students.forEach(System.out::println);
        pressToContinue(scanner);
    }

    private static void pressToContinue(Scanner scanner) {
        if (scanner.hasNextLine()) scanner.nextLine();
        System.out.println("Precione enter para continuar...");
        scanner.nextLine();
    }

}

