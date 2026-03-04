package br.org.institutoacqua.intranet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity // Isso avisa ao Spring: "Transforme esta classe em uma tabela"
public class Aviso {

    @Id // Define que este é o identificador único (Chave Primária)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O banco vai gerar o ID automaticamente (1, 2, 3...)
    private Long id;

    private String titulo;
    private String conteudo;
    private LocalDate dataPublicacao;

    // Construtor vazio (obrigatório para o JPA)
    public Aviso() {
    }

    // Getters e Setters (Necessários para o Java ler e gravar os dados)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }

    public LocalDate getDataPublicacao() { return dataPublicacao; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
}