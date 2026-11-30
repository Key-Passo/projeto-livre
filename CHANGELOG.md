\# Histórico de Alterações — Projeto Livre



Este documento registra as modificações, funcionalidades implementadas e etapas de desenvolvimento da Agenda de Anotações.



\## 30/11/2026 — Estrutura inicial e operações CRUD



\### Estrutura do projeto

\- Organização dos pacotes `model`, `dao` e `util`.

\- Configuração do projeto Java no Eclipse.

\- Organização dos arquivos relacionados ao banco de dados.



\### Classes desenvolvidas

\- `Anotacao.java`: representação dos dados de uma anotação.

\- `Conexao.java`: configuração da conexão com o banco de dados MySQL utilizando JDBC.

\- `AnotacaoDAO.java`: implementação do acesso e gerenciamento dos dados.



\### Funcionalidades implementadas

\- Cadastro de anotações.

\- Listagem de anotações.

\- Atualização de anotações.

\- Exclusão de anotações.



\### Testes realizados

Foram criadas classes de teste para verificar as quatro operações CRUD. Todas foram executadas com sucesso.



\### Próximas etapas

\- Implementação de categorias e favoritos.

\- Desenvolvimento da funcionalidade de pesquisa.

\- Criação da interface gráfica.

\- Integração da interface com o banco de dados.

## 30/11/2026 — Implementação de categorias, favoritos e pesquisa

### Melhorias na classe Anotacao
- Inclusão do atributo `categoria`.
- Inclusão do atributo `favorito`.
- Atualização dos construtores, getters e setters.

### Melhorias no AnotacaoDAO
- Atualização do cadastro para salvar categorias e favoritos.
- Atualização da listagem para recuperar os novos atributos.
- Atualização da edição para modificar categorias e favoritos.
- Implementação do método `buscarPorTitulo()` para pesquisar anotações pelo título.

### Testes realizados
- Cadastro de anotação com categoria e favorito.
- Listagem das anotações com os novos atributos.
- Atualização da categoria e do status de favorito.
- Pesquisa de anotações pelo título.

Todas as funcionalidades implementadas foram executadas e testadas com sucesso.

### Próximas etapas
- Desenvolvimento da interface gráfica utilizando Java Swing.
- Criação da tela principal.
- Implementação das telas de cadastro e edição.
- Integração da interface gráfica com o banco de dados.

