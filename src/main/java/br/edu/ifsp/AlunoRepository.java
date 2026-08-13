package br.edu.ifsp;

import br.edu.ifsp.dao.AlunoDao;
import br.edu.ifsp.model.Aluno;
import br.edu.ifsp.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AlunoRepository {

    private static EntityManager em;

    public AlunoRepository() {
        em = JPAUtil.getEntityManager();
    }

    public void close() {
        em.close();
    }

    public void persist(Aluno aluno) {
        AlunoDao dao = new AlunoDao(em);

        if (!em.getTransaction().isActive())
            em.getTransaction().begin();

        dao.register(aluno);

        em.getTransaction().commit();
        System.out.println("Aluno adicionado com sucesso.");
    }

    public void remove(String name) {
        try {
            AlunoDao dao = new AlunoDao(em);
            if (!em.getTransaction().isActive())
                em.getTransaction().begin();

            Aluno aluno = dao.findByName(name);
            dao.remove(aluno);

            em.getTransaction().commit();
            System.out.println("Aluno removido com sucesso.");
        } catch (NoResultException e) {
            System.out.println("O aluno não exist.");
        }
    }

    public void update(Scanner scanner, Aluno a) {
        System.out.print("Digite o nome: ");
        String newName = scanner.nextLine().trim();
        a.setNome(newName);

        System.out.print("Digite o RA: ");
        String ra = scanner.nextLine().trim();
        a.setRa(ra);

        System.out.print("Digite o email: ");
        String email = scanner.nextLine().trim();
        a.setEmail(email);

        BigDecimal[] scores = new BigDecimal[3];
        for (int i = 0; i < 3; i++) {
            System.out.printf("Digite a nota %d: ", i + 1);
            scores[i] = scanner.nextBigDecimal();
        }
        a.setNota1(scores[0]);
        a.setNota2(scores[1]);
        a.setNota3(scores[2]);

        System.out.println("Dados atualizados com sucesso.");
    }

    public Optional<Aluno> findByName(String name) {
        try {
            AlunoDao dao = new AlunoDao(em);
            if (!em.getTransaction().isActive())
                em.getTransaction().begin();

            Aluno aluno = dao.findByName(name);

            em.getTransaction().commit();

            return Optional.of(aluno);

        } catch (NoResultException e) {
            System.out.println("O aluno não existe.");
            return Optional.empty();
        }
    }

    public List<Aluno> getAll() {
        AlunoDao dao = new AlunoDao(em);
        if (!em.getTransaction().isActive())
            em.getTransaction().begin();

        List<Aluno> students = dao.getAll();

        em.getTransaction().commit();

        return students;
    }
}
