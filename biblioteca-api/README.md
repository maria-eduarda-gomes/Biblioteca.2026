# Biblioteca API REST

API REST desenvolvida com **Java 17 + Spring Boot 3** para gerenciamento de uma biblioteca, com as entidades **Autor** e **Livro**.

## Endpoints

### Autores — `/api/autores`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/autores` | Lista todos os autores |
| GET | `/api/autores/{id}` | Busca autor por ID |
| POST | `/api/autores` | Cria novo autor |
| PUT | `/api/autores/{id}` | Atualiza autor |
| DELETE | `/api/autores/{id}` | Remove autor |

### Livros — `/api/livros`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/livros` | Lista todos os livros |
| GET | `/api/livros/{id}` | Busca livro por ID |
| GET | `/api/livros/autor/{autorId}` | Lista livros de um autor |
| POST | `/api/livros` | Cria novo livro |
| PUT | `/api/livros/{id}` | Atualiza livro |
| DELETE | `/api/livros/{id}` | Remove livro |

## Exemplos de JSON

**POST /api/autores**
```json
{
  "nome": "Machado de Assis",
  "nacionalidade": "Brasileiro"
}
```

**POST /api/livros**
```json
{
  "titulo": "Dom Casmurro",
  "isbn": "978-85-359-0277-5",
  "anoPublicacao": 1899,
  "genero": "Romance",
  "autorId": 1
}
```

## Modelo de Dados

```
Autor (1) ──────────── (N) Livro
  id                        id
  nome                      titulo
  nacionalidade             isbn
                            anoPublicacao
                            genero
                            autor_id (FK)
```

## Dados de Exemplo

A aplicação carrega automaticamente dados de exemplo ao iniciar:
- **Autores**: Machado de Assis, Clarice Lispector
- **Livros**: Dom Casmurro, Memórias Póstumas, A Hora da Estrela, Perto do Coração Selvagem
