# Livraria — Sistema de Empréstimo de Livros

Aplicação de console em Java para controlar o empréstimo de livros de uma biblioteca.

Desafio proposto pela Rocketseat.

> **Status:** em desenvolvimento. O código ainda não foi publicado neste repositório.

## Funcionalidades

Ainda não há funcionalidades implementadas. O escopo planejado está em [Próximos passos](#próximos-passos).

## Estrutura das classes (planejada)

| Classe | Responsabilidade | Atributos |
|---|---|---|
| `Livro` | Representa um livro do acervo | `id`, `titulo`, `autor`, `disponivel`, `dataCadastro`, `dataAtualizacao` |
| `Autor` | Representa o autor de um livro | `id`, `nome`, `dataNascimento` |
| `Emprestimo` | Registra a retirada de um livro por um cliente | `id`, `livro`, `nomeCliente`, `dataEmprestimo`, `dataDevolucao` |
| `Biblioteca` | Guarda e gerencia os livros, autores e empréstimos | listas de livros, autores e empréstimos |

## Conceitos de Java aplicados

- Classes e objetos para modelar o domínio da biblioteca.
- Listas (`List`) para armazenar livros, autores e empréstimos em memória.
- Entrada do usuário pelo terminal com `Scanner`.
- Laço de repetição para manter o programa ativo até o usuário encerrar.

## Como rodar

Pré-requisito: JDK 21 ou superior.

```bash
javac -d out $(find src -name "*.java")
java -cp out com.gabeagust.livraria.Main
```

## Próximos passos

Fluxo principal:

- Perguntar ao usuário, em loop, se ele quer ver os livros disponíveis.
- Listar apenas os livros que não estão emprestados.
- Registrar o empréstimo a partir do id do livro e do nome do cliente.
- Marcar o livro emprestado como indisponível.
- Exibir uma mensagem de encerramento quando o usuário sair.

Melhorias:

- Menu interativo com várias opções.
- Cadastro de novos livros durante a execução.
- Classe `Cliente` (`id`, `nome`, `email`) com cadastro, listagem e histórico de empréstimos.
- Busca de livros por título ou por autor.
- Filtros por gênero ou por data de cadastro.
