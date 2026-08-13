package br.edu.ifsp.dao;

import br.edu.ifsp.model.Aluno;
import jakarta.persistence.EntityManager;

import java.util.List;

public class AlunoDao {

    private final EntityManager em;

    public AlunoDao(EntityManager em) {
        this.em = em;
    }

    public void register(Aluno a) {
        em.persist(a);
    }

    public void remove(Aluno a) {
        em.remove(a);
    }

    public Aluno findByName(String nome) {
        String spql = "SELECT a FROM Aluno a WHERE a.nome = :n";
        return em.createQuery(spql, Aluno.class)
                .setParameter("n", nome)
                .getSingleResult();
    }

    public List<Aluno> getAll() {
        String jpql = "SELECT a FROM Aluno a";
        return em.createQuery(jpql, Aluno.class).getResultList();
    }
}
