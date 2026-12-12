# Diagrama de Classes UML

## Agenda de Anotações — KeyPasso

```mermaid
classDiagram
    class Anotacao {
        -int id
        -String titulo
        -String texto
        -LocalDateTime dataCriacao
        -String categoria
        -boolean favorito
        +getId() int
        +getTitulo() String
        +getTexto() String
        +getDataCriacao() LocalDateTime
        +getCategoria() String
        +isFavorito() boolean
        +setTitulo(String titulo)
        +setTexto(String texto)
        +setCategoria(String categoria)
        +setFavorito(boolean favorito)
    }

    class AnotacaoDAO {
        -ConfiguracaoInicial config
        +inserir(Anotacao anotacao)
        +listar() ArrayList
        +atualizar(Anotacao anotacao)
        +excluir(int id)
        +buscarPorTitulo(String titulo) ArrayList
    }

    class AnotacaoController {
        -AnotacaoDAO dao
        +inserir(Anotacao anotacao)
        +listar() ArrayList
        +atualizar(Anotacao anotacao)
        +excluir(int id)
        +buscarPorTitulo(String titulo) ArrayList
    }

    class AnotacaoView
    class JPanel
    class ConfiguracaoInicial
    class InicializadorBanco
    class Conexao

    JPanel <|-- AnotacaoView
    AnotacaoView --> AnotacaoController
    AnotacaoController --> AnotacaoDAO
    AnotacaoDAO ..> Anotacao
    AnotacaoDAO --> ConfiguracaoInicial
    AnotacaoDAO ..> Conexao
    InicializadorBanco ..> Conexao
```

O diagrama representa as principais classes da aplicação, suas responsabilidades e dependências.
