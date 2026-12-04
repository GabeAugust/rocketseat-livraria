# Livraria — Sistema de Empréstimo de Livros

Aplicação de console em Java para controlar o empréstimo de livros de uma biblioteca.

Desafio proposto pela Rocketseat.

## Funcionalidades

O programa abre um menu em loop com as opções abaixo:

| Opção | Ação |
|---|---|
| `1` | Listar todos os livros (com status Disponível ou Emprestado) |
| `2` | Adicionar um livro (título e autor) |
| `3` | Buscar livro por título, autor ou id |
| `4` | Listar clientes |
| `5` | Adicionar cliente (nome e e-mail, com validação) |
| `6` | Cadastrar empréstimo |
| `7` | Listar empréstimos pendentes |
| `8` | Devolver livro |
| `0` | Sair |

Os dados iniciais vêm do arquivo `biblioteca.csv`. Tudo o que for cadastrado durante a execução fica só em memória e se perde ao encerrar o programa.

## Estrutura do projeto

```
src/com/gabeagust/livraria/
├── Main.java
├── model/      Author, Book, Customer, Loan, Library
├── service/    LibraryService, LoanService
└── utils/      Menu, BookSearch, CustomerSearch, LibraryCsvLoader, LibraryData
```

| Classe | Responsabilidade |
|---|---|
| `Book` | Livro do acervo: `id`, `title`, `author`, `available`, `registrationDate`, `lastUpdatedDate` |
| `Author` | Autor do livro: `id`, `name`, `dateOfBirth` |
| `Customer` | Cliente da biblioteca: `id`, `name`, `email` |
| `Loan` | Empréstimo: `id`, `customer`, `book`, `loanDate`, `returnDate` (nula enquanto o livro não volta) |
| `Library` | Guarda as listas de livros, autores, clientes e empréstimos |
| `LibraryService` | Camada usada pelo menu para operar sobre a `Library` |
| `LoanService` | Regra de criação de empréstimo (impede emprestar livro já emprestado) |
| `Menu` | Interação com o usuário pelo console |
| `BookSearch` / `CustomerSearch` | Busca com pontuação de relevância |
| `LibraryCsvLoader` | Lê o `biblioteca.csv` e monta livros, clientes e empréstimos |

## Documentação

- [Diagrama de classes](docs/class-diagram.md)
- [Fluxo atual do programa](docs/current-flow.md)

## Formato do `biblioteca.csv`

Cada linha é um empréstimo. A primeira linha é o cabeçalho.

```csv
bookTitle,authorName,customerName,customerEmail,loanDate,returnDate
Dom Casmurro,Machado de Assis,Ana Souza,ana.souza@exemplo.com,2026-09-01,2026-09-12
Capitães da Areia,Jorge Amado,João Ribeiro,joao.ribeiro@exemplo.com,2026-11-05,
```

- Datas no formato `AAAA-MM-DD`.
- `returnDate` vazio significa empréstimo ainda pendente, e o livro começa como indisponível.
- Livros e clientes repetidos são agrupados pelo título e pelo e-mail.
- Campos com vírgula não são suportados.
- Um livro só entra no acervo se aparecer em alguma linha do arquivo.

## Como rodar

Pré-requisito: JDK 17 ou superior (o código usa `record` e text blocks).

Execute a partir da **raiz do projeto**, porque o `biblioteca.csv` é lido pelo caminho relativo.

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out com.gabeagust.livraria.Main
```

No IntelliJ, rode a classe `Main` com o diretório de trabalho na raiz do projeto.

## Conceitos de Java aplicados

- Classes e objetos para modelar o domínio da biblioteca.
- Listas (`List`) para guardar livros, clientes e empréstimos em memória.
- Entrada do usuário pelo terminal com `Scanner`.
- `record`, text blocks e `String.formatted`.
- Leitura de arquivo com `java.nio.file` e datas com `java.time`.
- Exceções para regras de negócio (livro já emprestado, e-mail inválido, empréstimo já devolvido).

## Diferenças em relação ao enunciado

- O loop inicial "quer ver os livros? SIM/NÃO" foi substituído por um menu completo, como sugerido em "Indo além".
- A listagem do menu mostra todos os livros, não só os disponíveis.
- O programa não encerra sozinho após um empréstimo. Ele volta ao menu.
- `nomeCliente` em `Emprestimo` virou um objeto `Customer`.

## Próximos passos

- Opção para listar só os livros disponíveis.
- Consulta do histórico de empréstimos por cliente.
- Filtros por gênero e por data de cadastro.
- Salvar os dados de volta no CSV ao sair.
- Preencher `dateOfBirth` do autor e a lista de autores da `Library`.
- Testes automatizados para as buscas e para o `LoanService`.
