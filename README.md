# 📝 KeyPasso — Agenda de Anotações

Projeto livre desenvolvido para a disciplina de Programação Orientada a Objetos (POO) — IFCE, Campus Maranguape, 2026.2.

## Sobre o projeto

A Agenda de Anotações é um módulo do KeyPasso voltado à organização pessoal de ideias, lembretes, estudos e informações importantes.

## Funcionalidades

- Cadastro, visualização, edição e exclusão de anotações.
- Pesquisa instantânea.
- Organização por categorias.
- Marcação de favoritos.
- Visualização em lista e cartões.
- Interface gráfica responsiva.
- Persistência de dados no MySQL.
- Inicialização do banco mediante autorização do usuário.

## Tecnologias

- Java 25
- Java Swing
- MySQL
- JDBC
- Eclipse IDE
- Git e GitHub

## Arquitetura

O projeto utiliza MVC e DAO, separando a interface gráfica, o controle das operações, a representação dos dados e a persistência.

## Documentação

- [Diagrama Entidade-Relacionamento](database/DER/README.md)
- [Diagrama Lógico](database/DL/README.md)
- [Script SQL](database/scripts/anotacoes.sql)
- [Diagrama de Classes UML](docs/uml/README.md)

## Como executar

1. Instale o Java 25 e o MySQL 8.
2. Clone este repositório.
3. Importe o projeto no Eclipse.
4. Execute a classe principal.Principal.
5. Informe a senha do MySQL, caso solicitada.
6. Autorize a criação do banco e da tabela, caso necessário.

## Equipe KeyPasso

- Hanna Sophia
- Lívia Aparecida
- Nicolas John
- Samira Gomes
- Kaylane Rebeca

## Projetos relacionados

- [Sistema de Login](https://github.com/Key-Passo/sistema-login)
- [Agenda de Contatos](https://github.com/Key-Passo/agenda-contatos)
- [Organização KeyPasso](https://github.com/Key-Passo)

## Referências

- [Agenda de Contatos — Professor Roger Moura Sarmento](https://github.com/rogermsarmento/agenda-contatos)

## Licença

Consulte o arquivo LICENSE.
