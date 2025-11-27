package br.edu.univille.poo.ai;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
public class Sugestao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String genero;

    @Column(length = 5000)
    private String respostaDaIA;

    public Sugestao() {
    }

    public Sugestao(String genero, String respostaDaIA) {
        this.genero = genero;
        this.respostaDaIA = respostaDaIA;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getRespostaDaIA() {
        return respostaDaIA;
    }

    public void setRespostaDaIA(String respostaDaIA) {
        this.respostaDaIA = respostaDaIA;
    }
}