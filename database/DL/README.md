# Diagrama Lógico

## Relação: ANOTACOES

| Atributo | Domínio lógico | Restrição |
|---|---|---|
| id | Inteiro | Chave primária |
| titulo | Texto de até 100 caracteres | Obrigatório |
| texto | Texto longo | Opcional |
| data_criacao | Data e hora | Opcional |
| categoria | Texto de até 50 caracteres | Opcional |
| favorito | Booleano | Opcional |

O modelo lógico é independente do SGBD.

As especificações físicas de armazenamento estão presentes no script SQL.
