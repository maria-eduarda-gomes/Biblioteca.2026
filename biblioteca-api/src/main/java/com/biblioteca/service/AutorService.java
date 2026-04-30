package com.biblioteca.service;

import com.biblioteca.dto.AutorDTO;
import com.biblioteca.model.Autor;
import com.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<AutorDTO> listarTodos() {
        return autorRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public AutorDTO buscarPorId(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor não encontrado com id: " + id));
        return toDTO(autor);
    }

    public AutorDTO criar(AutorDTO dto) {
        Autor autor = toEntity(dto);
        Autor salvo = autorRepository.save(autor);
        return toDTO(salvo);
    }

    public AutorDTO atualizar(Long id, AutorDTO dto) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor não encontrado com id: " + id));
        autor.setNome(dto.getNome());
        autor.setNacionalidade(dto.getNacionalidade());
        return toDTO(autorRepository.save(autor));
    }

    public void deletar(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new RuntimeException("Autor não encontrado com id: " + id);
        }
        autorRepository.deleteById(id);
    }

    public AutorDTO toDTO(Autor autor) {
        return new AutorDTO(autor.getId(), autor.getNome(), autor.getNacionalidade());
    }

    private Autor toEntity(AutorDTO dto) {
        return new Autor(dto.getNome(), dto.getNacionalidade());
    }
}
