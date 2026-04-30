package com.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;

public class AutorDTO {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String nacionalidade;

    public AutorDTO() {}

    public AutorDTO(Long id, String nome, String nacionalidade) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String nacionalidade) { this.nacionalidade = nacionalidade; }
}
