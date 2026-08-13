package br.edu.ifsp.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;
    private String ra;
    private String email;
    private BigDecimal nota1;
    private BigDecimal nota2;
    private BigDecimal nota3;

    public Aluno() {}

    public Aluno(String nome, String ra, String email, BigDecimal nota1, BigDecimal nota2, BigDecimal nota3) {
        this.nome = nome;
        this.ra = ra;
        this.email = email;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    private double getAverage() {
        return (nota1.doubleValue() + nota2.doubleValue() + nota3.doubleValue()) / 3;
    }

    private String getSituation() {
        return getAverage() < 4 ? "Reprovado" :
                getAverage() >= 6 ? "Aprovado" : "Recuperação";
    }

    @Override
    public String toString() {
        return String.format("""
                
                Nome: %s
                Email: %s
                RA: %s
                Notas: %.2f - %.2f - %.2f
                Média: %.2f
                Situação: %s
                """,
                nome, email, ra, nota1, nota2, nota3, getAverage(), getSituation());
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getNota1() {
        return nota1;
    }

    public void setNota1(BigDecimal nota1) {
        this.nota1 = nota1;
    }

    public BigDecimal getNota2() {
        return nota2;
    }

    public void setNota2(BigDecimal nota2) {
        this.nota2 = nota2;
    }

    public BigDecimal getNota3() {
        return nota3;
    }

    public void setNota3(BigDecimal nota3) {
        this.nota3 = nota3;
    }
}