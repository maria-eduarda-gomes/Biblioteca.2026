package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LivroDTO {

    private Long id;

    @NotBlank(message = "Título é obrigatório")
    private String titulo;

    private String isbn;

    @Positive(message = "Ano deve ser positivo")
    private Integer anoPublicacao;

    private String genero;

    @NotNull(message = "ID do autor é obrigatório")
    private Long autorId;

    private String autorNome;

    public LivroDTO() {}

    public LivroDTO(Long id, String titulo, String isbn, Integer anoPublicacao,
                    String genero, Long autorId, String autorNome) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.genero = genero;
        this.autorId = autorId;
        this.autorNome = autorNome;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(Integer anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }

    public String getAutorNome() { return autorNome; }
    public void setAutorNome(String autorNome) { this.autorNome = autorNome; }
}
